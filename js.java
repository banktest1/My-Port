// 1. ระบบ Smooth Scroll เมื่อคลิก Link
document.querySelectorAll('nav a, .btn').forEach(anchor => {
    anchor.addEventListener('click', function(e) {
        const href = this.getAttribute('href');
        if (href.startsWith('#')) {
            e.preventDefault();
            const target = document.querySelector(href);
            if (target) {
                window.scrollTo({
                    top: target.offsetTop - 70,
                    behavior: 'smooth'
                });
            }
        }
    });
});

// 2. เปลี่ยนสี Navbar เมื่อมีการ Scroll
window.addEventListener('scroll', () => {
    const nav = document.querySelector('nav');
    if (window.scrollY > 100) {
        nav.style.padding = '1rem 10%';
        nav.style.background = 'rgba(0, 0, 0, 0.98)';
    } else {
        nav.style.padding = '1.5rem 10%';
        nav.style.background = 'rgba(18, 18, 18, 0.95)';
    }
});