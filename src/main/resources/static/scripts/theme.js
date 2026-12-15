document.addEventListener("DOMContentLoaded", () => {
  const themeButtons = document.querySelectorAll(".theme-toggle__btn");
  const htmlElement = document.documentElement;

  const sunIcon = document.getElementById("icon-sun");
  const moonIcon = document.getElementById("icon-moon");

  function setTheme(theme) {
    if (theme === "dark") {
      htmlElement.classList.add("dark-theme");

      sunIcon.src = "images/icons/light/ic_sun.svg";
      moonIcon.src = "images/icons/light/ic_moon.svg";
    } else {
      htmlElement.classList.remove("dark-theme");

      sunIcon.src = "images/icons/dark/ic_sun.svg";
      moonIcon.src = "images/icons/dark/ic_moon.svg";
    }

    themeButtons.forEach((btn) => {
      btn.classList.toggle(
          "theme-toggle__btn--active",
          btn.dataset.theme === theme
      );
    });

    document.querySelectorAll(".card__title-btn img").forEach((img) => {
      img.src = `images/icons/${theme === "dark" ? "light" : "dark"}/ic_copy.svg`;
    });

    localStorage.setItem("theme", theme);
  }

  themeButtons.forEach((btn) => {
    btn.addEventListener("click", () => {
      setTheme(btn.dataset.theme);
    });
  });

  const savedTheme = localStorage.getItem("theme") || "light";
  setTheme(savedTheme);
});