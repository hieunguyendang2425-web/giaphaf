// File: js/tree.js (ĐÃ SỬA LẠI ĐỂ DÙNG POPUP)
(function () {
    'use strict';

    // === CẤU HÌNH ===
    const CONTEXT_PATH = window.CONTEXT_PATH || '/GiaPha';
    const DATA_URL = CONTEXT_PATH + '/api/family-data'; 
    const ROOT = document.getElementById('tree');
    const CSS = {
        highlight: 'highlighted',
        dim: 'dimmed',
        pulse: 'pulse-once',
        shake: 'shake'
    };

    // === THÊM MỚI: Biến toàn cục để lưu danh sách phẳng ===
    let flatDataGlobal = []; 
    let treeData = null; // object root
    let hoveredId = null;
    let hoveredRelations = [];

    // Khởi động
    init();

    async function init() {
        if (!ROOT) return console.error('Không tìm thấy #tree trong DOM');

        try {
            const res = await fetch(DATA_URL, { cache: 'no-store' });
            if (!res.ok) throw new Error('Lỗi mạng: ' + res.status + ' ' + res.statusText);
            
            const flatData = await res.json();
            flatDataGlobal = flatData; // <-- THÊM MỚI: Lưu dữ liệu vào biến toàn cục
            console.log('Dữ liệu phẳng từ server:', flatData);

            treeData = buildTree(flatData || []);
            if (!treeData) {
                ROOT.innerHTML = '<p style="color:red; text-align:center;">Lỗi: Không tìm thấy người gốc (root) trong dữ liệu.</p>';
                updateHeaderStats(null);
                return;
            }

            console.log('Dữ liệu cây đã biến đổi:', treeData);
            renderTree(treeData);
            updateHeaderStats(treeData);
            attachSearchHandlers();
            
        } catch (err) {
            console.error('Lỗi khi tải dữ liệu gia phả:', err);
            if (ROOT) ROOT.innerHTML = `<p style="color:red; text-align:center;">Không thể tải dữ liệu cây gia phả. (Lỗi: ${escapeHtml(err.message)})</p>`;
            updateHeaderStats(null);
        }
    }

    // ------------------- BUILD TREE -------------------
    function buildTree(flatData) {
        if (!Array.isArray(flatData)) return null;
        const map = new Map();

        flatData.forEach(raw => {
            const id = parseId(raw.id);
            if (id == null) return; 
            const node = Object.assign({}, raw);
            node.id = id;
            node.children = [];
            node.spouse = null;
            node.isSpouse = false;
            map.set(id, node);
        });

        map.forEach(node => {
            if (Array.isArray(node.childrenIds) && node.childrenIds.length) {
                node.childrenIds.forEach(cid => {
                    const cId = parseId(cid);
                    if (cId != null && map.has(cId)) node.children.push(map.get(cId));
                });
            }
        });

        map.forEach(node => {
            if (!node.children.length) { 
                for (const potential of map.values()) {
                    const father = parseId(potential.id_cha);
                    const mother = parseId(potential.id_me);
                    if (father === node.id || mother === node.id) {
                        node.children.push(potential);
                    }
                }
            }
        });

        map.forEach(node => {
            const sid = parseId(node.spouseId);
            if (sid != null && map.has(sid)) {
                const partner = map.get(sid);
                if (!node.spouse) node.spouse = partner;
                if (!partner.spouse) partner.spouse = node;
                node.isSpouse = true;
                partner.isSpouse = true;
            }
        });

        const roots = [];
        map.forEach(node => {
            const hasFather = parseId(node.id_cha) != null && map.has(parseId(node.id_cha));
            const hasMother = parseId(node.id_me) != null && map.has(parseId(node.id_me));
            if (!hasFather && !hasMother && !node.isSpouse) roots.push(node);
        });

        if (!roots.length) {
            map.forEach(node => {
                const hasFather = parseId(node.id_cha) != null && map.has(parseId(node.id_cha));
                const hasMother = parseId(node.id_me) != null && map.has(parseId(node.id_me));
                if (!hasFather && !hasMother) roots.push(node);
            });
        }
        return roots[0] || map.values().next().value || null;
    }

    // ------------------- RENDER -------------------
    function renderTree(rootData) {
        if (!ROOT) return;
        ROOT.innerHTML = ''; // clear
        if (!rootData) return;

        const gen1 = createEl('div', 'generation');
        gen1.appendChild(renderCouple(rootData, rootData.spouse));
        ROOT.appendChild(gen1);

        const gen2 = createEl('div', 'generation');
        (rootData.children || []).forEach(parent => {
            const branch = createEl('div', 'branch');
            branch.appendChild(renderCouple(parent, parent.spouse));

            if (parent.children && parent.children.length) {
                const group = createEl('div', 'children-group');
                parent.children.forEach(ch => {
                    const node = createEl('div', 'child-node');
                    node.appendChild(renderMember(ch));
                    group.appendChild(node);
                });
                branch.appendChild(group);
            }
            gen2.appendChild(branch);
        });
        ROOT.appendChild(gen2);
    }

    function renderCouple(person, spouse) {
        const wrap = createEl('div', 'couple', {
            'data-person-id': String(person?.id || ''),
            'data-spouse-id': String(spouse?.id || '')
        });
        wrap.appendChild(renderMember(person));
        if (spouse) {
            wrap.appendChild(createEl('div', 'marriage-line'));
            wrap.appendChild(renderMember(spouse, true));
        }
        return wrap;
    }

    // === SỬA LẠI HÀM NÀY ===
    function renderMember(m, isSpouse = false) {
        if (!m) return createEl('div', 'member empty');

        const card = createEl('div', 'member', { 'data-id': String(m.id) });
        if (m.gender) card.classList.add(String(m.gender));

        const avatar = createEl('div', 'avatar');
        const firstChar = getAvatarChar(m.name);
        const color = m.gender === 'male' ? '0056b3' : 'c90076';
        const safeText = encodeURIComponent(firstChar);
        avatar.innerHTML = `<img src="https://placehold.co/46x46/${color}/ffffff?text=${safeText}" alt="${escapeHtml(m.name || '')}" class="person-avatar-v2">`;

        const nameEl = createEl('div', 'name'); nameEl.textContent = m.name || '';
        const yearEl = createEl('div', 'year'); yearEl.textContent = m.year || '';

        card.appendChild(avatar);
        card.appendChild(nameEl);
        card.appendChild(yearEl);

        // Giữ nguyên sự kiện hover (đã sửa để chỉ highlight 1 mình)
        card.addEventListener('mouseenter', () => handleHover(m.id));
        card.addEventListener('mouseleave', clearHover);

        // === THAY ĐỔI QUAN TRỌNG: Bỏ thẻ <a>, thay bằng click ===
        card.addEventListener('click', (e) => {
            e.preventDefault(); 
            showDetails(m); // 'm' là object đầy đủ (person)
        });

        // Trả về card, không phải link
        return card;
    }

    // ------------------- UTIL -------------------
    function createEl(tag, cls, attrs = {}) { /* (Giữ nguyên) */ 
        const el = document.createElement(tag);
        if (cls) el.className = cls;
        Object.entries(attrs || {}).forEach(([k, v]) => {
            if (v === undefined || v === null) return;
            el.setAttribute(k, String(v));
        });
        return el;
    }
    function parseId(x) { /* (Giữ nguyên) */
        if (x === undefined || x === null) return null;
        const n = Number(x);
        return Number.isNaN(n) ? null : n;
    }
    function escapeHtml(s) { /* (Giữ nguyên) */
        if (!s) return '';
        return String(s).replace(/[&<>"']/g, ch => ({ '&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":"&#39;" })[ch]);
    }
    function getAvatarChar(name) { /* (Gi̟ữ nguyên) */
        if (!name) return '?';
        const parts = String(name).trim().split(/\s+/);
        const last = parts[parts.length - 1] || parts[0] || '';
        return last.substring(0, 1).toUpperCase();
    }

    // ------------------- STATS -------------------
    function updateHeaderStats(dataset) { /* (Giữ nguyên) */
        const qs = sel => document.querySelector(sel);
        if (!qs('#clan-title')) return;
        if (!dataset) {
            qs('#clan-title').textContent = 'Gia phả';
            qs('#tree-title') && (qs('#tree-title').textContent = 'Sơ đồ Cây Gia Phả');
            qs('#member-count') && (qs('#member-count').textContent = '0');
            qs('#generation-count') && (qs('#generation-count').textContent = '0');
            return;
        }
        const rootName = dataset.name || '';
        const surname = rootName.split(' ')[0] || '';
        qs('#clan-title').textContent = `Gia phả Họ Nguyễn Đăng`;
        qs('#tree-title') && (qs('#tree-title').textContent = `Cây Gia Phả Họ Nguyễn Đăng`);
        const count = countMembers(dataset);
        qs('#member-count') && (qs('#member-count').textContent = String(count));
        const depth = maxDepth(dataset);
        qs('#generation-count') && (qs('#generation-count').textContent = String(depth));
    }
    function countMembers(node, seen = new Set()) { /* (Giữ nguyên) */
        if (!node || !node.id) return 0;
        let c = 0;
        if (!seen.has(node.id)) {
            seen.add(node.id); c += 1;
        }
        if (node.spouse && node.spouse.id && !seen.has(node.spouse.id)) {
            seen.add(node.spouse.id); c += 1;
        }
        (node.children || []).forEach(ch => c += countMembers(ch, seen));
        return c;
    }
    function maxDepth(node) { /* (Giữ nguyên) */
        if (!node) return 0;
        if (!Array.isArray(node.children) || node.children.length === 0) return 1;
        return 1 + Math.max(...node.children.map(maxDepth));
    }

    // ------------------- SEARCH -------------------
    function attachSearchHandlers() { /* (Giữ nguyên) */ 
        const form = document.getElementById('search-form');
        const input = document.getElementById('search-input');
        if (!form || !input) return;
        form.addEventListener('submit', (e) => { e.preventDefault(); runSearch(input); });
        document.querySelector('.btn-search')?.addEventListener('click', () => runSearch(input));
    }
    function runSearch(input) { /* (Giữ nguyên) */
        const q = (input.value || '').trim().toLowerCase();
        if (!q) return;
        const cards = Array.from(document.querySelectorAll('.member'));
        const hit = cards.find(c => (c.querySelector('.name')?.textContent || '').toLowerCase().includes(q));
        if (hit) {
            hit.scrollIntoView({ behavior: 'smooth', block: 'center', inline: 'center' });
            hit.classList.add(CSS.pulse);
            setTimeout(() => hit.classList.remove(CSS.pulse), 700);
        } else {
            input.form?.classList.add(CSS.shake);
            setTimeout(() => input.form?.classList.remove(CSS.shake), 400);
        }
    }

    // ------------------- HIGHLIGHT -------------------
    function handleHover(id) {
        hoveredId = parseId(id);
        hoveredRelations = [hoveredId]; // <-- Sửa lại chỉ highlight 1 mình
        applyHighlight();
    }
    function clearHover() {
        hoveredId = null;
        hoveredRelations = [];
        applyHighlight();
    }
    function isHighlighted(id) { return hoveredRelations.includes(parseId(id)); }

    function applyHighlight() {
        // members
        document.querySelectorAll('.member').forEach(m => {
            const raw = m.getAttribute('data-id');
            const id = parseId(raw);
            const highlighted = id != null && isHighlighted(id);
            m.classList.toggle(CSS.highlight, highlighted);
            m.classList.toggle(CSS.dim, (!highlighted && hoveredId !== null));
        });
        // couples
        document.querySelectorAll('.couple').forEach(c => {
            const a = parseId(c.getAttribute('data-person-id'));
            const b = parseId(c.getAttribute('data-spouse-id'));
            const highlighted = (a != null && isHighlighted(a)) || (b != null && isHighlighted(b));
            c.classList.toggle(CSS.highlight, highlighted);
            c.classList.toggle(CSS.dim, (!highlighted && hoveredId !== null));
        });
        // groups
        document.querySelectorAll('.generation, .branch, .children-group, .child-node').forEach(group => {
            const anyOn = group.querySelector('.member.' + CSS.highlight) !== null;
            group.classList.toggle(CSS.highlight, anyOn);
            group.classList.toggle(CSS.dim, (!anyOn && hoveredId !== null));
        });
    }

    // Hàm findRelations và _find không còn cần thiết
    // (Vì chúng ta chỉ highlight 1 mình)
    function findRelations(id) {
        return [id]; // Chỉ trả về chính ID đó
    }
    function _find(id, data, relations) {
        return relations; // Không làm gì cả
    }


    // ==============================================
    // === THÊM HÀM NÀY VÀO CUỐI FILE (TRƯỚC DẤU '})();') ===
    // ==============================================
    /**
     * 4. HÀM HIỂN THỊ POPUP (Lấy từ V1)
     */
    function showDetails(person) {
        const detailsBox = document.getElementById('memberDetailsBox');
        if (!detailsBox) return; // Thoát nếu không có HTML

        // Lấy Map của tất cả nodes (dễ tìm)
        const nodesMap = new Map();
        flatDataGlobal.forEach(p => nodesMap.set(p.id, p));

        // 1. Điền thông tin cơ bản
        document.getElementById('detailName').textContent = person.name;
        document.getElementById('detailDoB').textContent = person.year;
        document.getElementById('detailGender').textContent = person.gender === 'male' ? 'Nam' : 'Nữ';
        const firstCharDetail = getAvatarChar(person.name);
        const color = person.gender === 'male' ? '0056b3' : 'c90076';
        document.getElementById('detailAvatar').src = `https://placehold.co/150x150/${color}/ffffff?text=${firstCharDetail}`;

        // 2. Tìm Vợ/Chồng
        let spouseName = "[Không có]";
        if (person.spouseId && nodesMap.has(person.spouseId)) {
            spouseName = nodesMap.get(person.spouseId).name;
        } else { // Tìm ngược (nếu là vợ)
            const spouse = flatDataGlobal.find(p => p.spouseId === person.id);
            if (spouse) spouseName = spouse.name;
        }
        document.getElementById('relSpouse').textContent = spouseName;

        // 3. Tìm Con (dùng childrenIds từ Servlet)
        let childrenNames = "[Không có]";
        if (person.childrenIds && person.childrenIds.length > 0) {
            childrenNames = person.childrenIds
                .map(id => nodesMap.has(id) ? nodesMap.get(id).name : '?')
                .join(', ');
        }
        document.getElementById('relChildren').textContent = childrenNames;

        // 4. Tìm Cha/Mẹ (dùng id_cha/id_me từ Servlet)
        let parentNames = "[Không có]";
        const father = nodesMap.get(parseId(person.id_cha));
        const mother = nodesMap.get(parseId(person.id_me));

        if (father) {
            parentNames = father.name;
        }
        if (mother) {
            if (parentNames !== "[Không có]") {
                parentNames += " và " + mother.name;
            } else {
                parentNames = mother.name;
            }
        }
        document.getElementById('relParents').textContent = parentNames;

        // 5. Thêm link "Sửa"
        const detailLeft = document.querySelector('.detail-left');
        const oldLink = detailLeft.querySelector('.edit-link');
        if (oldLink) oldLink.remove();
        
        const editLink = document.createElement('a');
        editLink.href = CONTEXT_PATH + `/edit-member?id=${person.id}`;
        editLink.textContent = '✏️ Sửa thông tin';
        editLink.className = 'edit-link';
        // Thêm sự kiện click cho link sửa
        editLink.onclick = (e) => {
             e.stopPropagation(); // Ngăn popup đóng lại
             // Chuyển hướng đến trang sửa
             window.location.href = editLink.href;
        };
        detailLeft.appendChild(editLink);
        
        // 6. Thêm nút đóng
        const closeButton = document.getElementById('closeDetails');
        closeButton.onclick = () => {
            detailsBox.classList.remove('active');
        };
        
        // 7. Đóng popup khi click ra ngoài (tùy chọn)
        // detailsBox.onclick = (e) => {
        //     if (e.target === detailsBox) {
        //         detailsBox.classList.remove('active');
        //     }
        // };

        // 8. Hiển thị
        detailsBox.classList.add('active');
    }

})(); // Dấu đóng của IIFE