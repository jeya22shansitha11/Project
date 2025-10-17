function rate(n) {
    document.getElementById("stars").value = n;
    const stars = document.querySelectorAll(".stars span");
    stars.forEach((star, index) => {
        star.style.color = index < n ? "gold" : "gray";
    });
}
