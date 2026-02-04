document.addEventListener("DOMContentLoaded", function () {
  const input = document.getElementById("searchInput");
  input.addEventListener("keyup", function () {
    const key = input.value.toLowerCase();
    document.querySelectorAll(".post-item").forEach((el) => {
      const t = el.querySelector(".post-title-text").innerText.toLowerCase();
      el.style.display = t.includes(key) ? "" : "none";
    });
  });
});
