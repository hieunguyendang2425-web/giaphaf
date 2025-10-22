document.addEventListener('DOMContentLoaded', function() {

    const treeCanvas = document.getElementById('treeCanvas');
    const treeSvg = document.getElementById('treeSvg');
    const detailsBox = document.getElementById('memberDetailsBox');
    const nodesById = {};
    
    // BIẾN TOÀN CỤC (Lấy từ file JSP)
    const CONTEXT_PATH = window.CONTEXT_PATH || ''; 

    // 1. GỌI SERVLET (Đã sửa URL)
    fetch(CONTEXT_PATH + '../home_giapha') // <-- PHẢI KHỚP VỚI SERVLET
        .then(response => {
            if (!response.ok) {
                throw new Error('Lỗi mạng: ' + response.statusText);
            }
            return response.json();
        })
        .then(familyData => {
            console.log("Dữ liệu nhận từ server:", familyData);
            if (Array.isArray(familyData) && familyData.length > 0) {
                drawTree(familyData);
            } else {
                 treeCanvas.innerHTML = '<p style="color:red; text-align:center;">Không có dữ liệu để hiển thị.</p>';
            }
        })
        .catch(error => {
            console.error('Lỗi khi tải dữ liệu gia phả:', error);
            treeCanvas.innerHTML = '<p style="color:red; text-align:center;">Không thể tải dữ liệu cây gia phả. Vui lòng kiểm tra Console (F12) để xem lỗi.</p>';
        });

    // Hàm chính để vẽ cây
    function drawTree(familyData) {
        // Vẽ node (đã giữ nguyên logic ban đầu)
        familyData.forEach(person => {
            const node = document.createElement('div');
            node.className = 'person-node ' + (person.gender === 'male' ? 'male' : 'female');
            node.id = 'node-' + person.id;
            node.style.position = 'absolute';
            node.style.left = person.x + 'px';
            node.style.top = person.y + 'px';
            node.innerHTML = person.name; // Nội dung node (để hiển thị tên)
            node.addEventListener('click', () => { showDetails(person, familyData); });
            treeCanvas.appendChild(node);
            nodesById[person.id] = node; 
        });

        // Vẽ đường nối (giữ nguyên)
        familyData.forEach(person => {
            if (person.spouseId && nodesById[person.spouseId] && person.gender === 'male') { 
                drawSvgLine(person, nodesById[person.spouseId], 'spouse');
            }
            if (person.childrenIds && person.childrenIds.length > 0) {
                person.childrenIds.forEach(childId => {
                    if (nodesById[childId]) {
                        drawSvgLine(person, nodesById[childId], 'child');
                    }
                });
            }
        });

        // Cập nhật SVG size (giữ nguyên)
        treeSvg.setAttribute('width', treeCanvas.scrollWidth + 100);
        treeSvg.setAttribute('height', treeCanvas.scrollHeight + 100);
    }
    
    // === HÀM VẼ ĐƯỜNG VUÔNG GÓC (<path>) ===
    function drawSvgLine(fromPerson, toNode, type) {
        const fromNode = nodesById[fromPerson.id];
        const fromRect = fromNode.getBoundingClientRect();
        const toRect = toNode.getBoundingClientRect();
        const fromTop = fromNode.offsetTop;
        const fromLeft = fromNode.offsetLeft;
        const toTop = toNode.offsetTop;
        const toLeft = toNode.offsetLeft;
        let x1, y1, x2, y2;
        const path = document.createElementNS('http://www.w3.org/2000/svg', 'path');
        path.setAttribute('fill', 'none');
        path.setAttribute('stroke', '#95a5a6');
        path.setAttribute('stroke-width', '2');
        if (type === 'spouse') {
            x1 = fromLeft + fromRect.width; y1 = fromTop + fromRect.height / 2; 
            x2 = toLeft; y2 = y1;
            path.setAttribute('d', `M${x1} ${y1} L${x2} ${y2}`);
        } else if (type === 'child') {
            x1 = fromLeft + fromRect.width / 2; y1 = fromTop + fromRect.height;
            x2 = toLeft + toRect.width / 2; y2 = toTop;
            const midY = y1 + (y2 - y1) / 2;
            const pathData = `M${x1} ${y1} V${midY} H${x2} V${y2}`;
            path.setAttribute('d', pathData);
        }
        treeSvg.appendChild(path);
    }
    
    // === HÀM HIỂN THỊ CHI TIẾT (Đã sửa link Sửa) ===
    function showDetails(person, familyData) {
        document.getElementById('detailName').textContent = person.name;
        document.getElementById('detailDoB').textContent = person.year; 
        document.getElementById('detailGender').textContent = person.gender === 'male' ? 'Nam' : 'Nữ';
        document.getElementById('detailAvatar').src = `...`; // Ảnh đại diện
        
        // Thêm link "Sửa"
        const detailLeft = document.querySelector('.detail-left');
        const oldLink = detailLeft.querySelector('.edit-link');
        if (oldLink) { oldLink.remove(); }
        const editLink = document.createElement('a');
        editLink.href = CONTEXT_PATH + `/edit-member?id=${person.id}`; // Sửa lại đường link
        editLink.textContent = '✏️ Sửa thông tin';
        detailLeft.appendChild(editLink);

        detailsBox.classList.add('active');
    }
});
