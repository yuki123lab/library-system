// ==================== 
// JavaScript 脚本
// 让页面有交互功能
// ====================

// 【1. 数据】模拟图书数据（以后从后端Java接口获取）
const books = [
    { id: '1', name: 'Java核心技术', type: '书籍', author: 'Cay Horstmann', status: 'available' },
    { id: '2', name: '国家地理杂志', type: '杂志', issue: '2024年第1期', status: 'borrowed' },
    { id: '3', name: 'Spring Boot实战', type: '电子书', format: 'PDF', status: 'available' },
    { id: '4', name: '算法导论', type: '书籍', author: 'Thomas Cormen', status: 'available' },
    { id: '5', name: '时代周刊', type: '杂志', issue: '2024年第2期', status: 'borrowed' }
];

// 页面加载完成后执行
document.addEventListener('DOMContentLoaded', function() {
    console.log('📚 图书馆系统已加载');
    
    // 初始化页面
    initPage();
});

// 【2. 初始化函数】设置页面所有功能
function initPage() {
    // 更新统计信息
    updateStats();
    
    // 绑定借阅按钮点击事件
    bindBorrowButtons();
    
    // 绑定搜索功能
    bindSearchFunction();
}

// 【3. 更新统计】动态计算图书数量
function updateStats() {
    const total = books.length;
    const available = books.filter(book => book.status === 'available').length;
    const borrowed = books.filter(book => book.status === 'borrowed').length;
    
    // 找到统计区域并更新内容
    const statsElement = document.querySelector('.stats p');
    statsElement.innerHTML = `
        图书总数：<strong>${total}本</strong> | 
        可借阅：<span style="color: #52c41a;">${available}本</span> | 
        已借出：<span style="color: #f5222d;">${borrowed}本</span>
    `;
    
    console.log(`📊 统计：共${total}本，可借${available}本，已借${borrowed}本`);
}

// 【4. 绑定借阅按钮】给所有按钮添加点击事件
function bindBorrowButtons() {
    // 获取所有未被禁用的按钮
    const buttons = document.querySelectorAll('button:not([disabled])');
    
    buttons.forEach((button, index) => {
        button.addEventListener('click', function() {
            // 找到对应的书名
            const bookCard = this.closest('.book-card');
            const bookName = bookCard.querySelector('h3').textContent;
            
            // 弹出确认框（模拟借阅）
            const confirmed = confirm(`确定要借阅《${bookName}》吗？`);
            
            if (confirmed) {
                // 模拟借阅成功
                alert(`✅ 借阅《${bookName}》成功！`);
                
                // 更新UI：变成已借出状态
                this.textContent = '已借出';
                this.disabled = true;
                
                // 更新状态文字
                const statusSpan = bookCard.querySelector('.status-available');
                if (statusSpan) {
                    statusSpan.textContent = '❌ 已借出';
                    statusSpan.className = 'status-borrowed';
                }
                
                // 更新数据统计
                const bookIndex = books.findIndex(b => b.name === bookName);
                if (bookIndex !== -1) {
                    books[bookIndex].status = 'borrowed';
                    updateStats();
                }
            }
        });
    });
}

// 【5. 搜索功能】实时筛选图书
function bindSearchFunction() {
    // 创建搜索框（如果还没有的话）
    const main = document.querySelector('main');
    
    // 检查是否已有搜索框
    if (!document.getElementById('search-input')) {
        const searchSection = document.createElement('section');
        searchSection.className = 'search-section';
        searchSection.innerHTML = `
            <input type="text" id="search-input" placeholder="🔍 输入书名搜索..." />
            <button id="search-btn">搜索</button>
        `;
        
        // 插入到统计信息后面
        const statsSection = document.querySelector('.stats');
        statsSection.after(searchSection);
        
        // 添加搜索框样式
        const style = document.createElement('style');
        style.textContent = `
            .search-section {
                background: white;
                padding: 1rem;
                border-radius: 8px;
                margin-bottom: 2rem;
                box-shadow: 0 2px 8px rgba(0,0,0,0.1);
                display: flex;
                gap: 1rem;
            }
            
            .search-section input {
                flex: 1;
                padding: 0.8rem;
                border: 1px solid #d9d9d9;
                border-radius: 6px;
                font-size: 1rem;
            }
            
            .search-section input:focus {
                outline: none;
                border-color: #667eea;
                box-shadow: 0 0 0 3px rgba(102,126,234,0.1);
            }
            
            .search-section button {
                width: auto;
                padding: 0.8rem 2rem;
                margin: 0;
            }
        `;
        document.head.appendChild(style);
    }
    
    // 绑定搜索事件
    const searchInput = document.getElementById('search-input');
    const searchBtn = document.getElementById('search-btn');
    
    // 点击搜索按钮
    searchBtn.addEventListener('click', performSearch);
    
    // 实时搜索（输入时立即过滤）
    searchInput.addEventListener('input', performSearch);
}

// 【6. 执行搜索】
function performSearch() {
    const keyword = document.getElementById('search-input').value.toLowerCase();
    const bookCards = document.querySelectorAll('.book-card');
    
    bookCards.forEach(card => {
        const bookName = card.querySelector('h3').textContent.toLowerCase();
        
        if (bookName.includes(keyword)) {
            card.style.display = 'block';  // 显示
        } else {
            card.style.display = 'none';   // 隐藏
        }
    });
    
    console.log(`🔍 搜索："${keyword}"`);
}

// 【7. 工具函数】获取当前时间（示例）
function getCurrentTime() {
    const now = new Date();
    return now.toLocaleString('zh-CN');
}

// 【8. 控制台彩蛋】
console.log('%c 图书馆管理系统 ', 'background: #667eea; color: white; font-size: 20px; padding: 10px; border-radius: 5px;');
console.log('%c前端技术栈：HTML5 + CSS3 + JavaScript ES6+', 'color: #667eea;');