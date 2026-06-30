// document.addEventListener('DOMContentLoaded', function () {
//     const syncBtn = document.getElementById('syncBtn');
//     const taskList = document.getElementById('taskList');
//
//     syncBtn.addEventListener('click', function () {
//         syncBtn.innerText = "Đang đồng bộ...";
//         syncBtn.disabled = true;
//
//         // Giả lập gọi API đồng bộ Gmail
//         setTimeout(() => {
//             syncBtn.innerText = "Đồng bộ Gmail";
//             syncBtn.disabled = false;
//
//             const demoTasks = [
//                 { title: "Review PR #24", sender: "teamlead@gmail.com" },
//                 { title: "Chuẩn bị báo cáo tuần", sender: "hr@company.com" },
//                 { title: "Meeting với khách hàng", sender: "client@partner.com" }
//             ];
//
//             taskList.innerHTML = demoTasks.map(t => `
//                 <div class="col-md-6 col-lg-4 mb-3">
//                     <div class="card p-3">
//                         <h5 class="card-title text-primary">${t.title}</h5>
//                         <p class="card-text text-muted">Người gửi: ${t.sender}</p>
//                     </div>
//                 </div>
//             `).join('');
//         }, 1500);
//     });
// });
