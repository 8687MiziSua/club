window.addEventListener("load", () => {
  const centerPicture = document.getElementById("center-picture");
  const popupSound = document.getElementById("popup-sound");
  const bgMusic = document.getElementById("bg-music");

  // --- FUNCTION TO CREATE & ANIMATE A NEW BOUNCING POP-UP ---
  function spawnPopup() {
    // 1. Create the pop-up container and image
    const popup = document.createElement("div");
    popup.className = "bouncing-popup";

    const img = document.createElement("img");
    img.src = "images/option.png"; // Separate image from your middle picture
    img.alt = "Bouncing Pop-up";
    popup.appendChild(img);

    document.body.appendChild(popup);

    // 2. Give each duplicate a random starting position & direction
    const popupWidth = 200;
    const popupHeight = 200;
    let posX = Math.random() * Math.max(0, window.innerWidth - popupWidth);
    let posY = Math.random() * Math.max(0, window.innerHeight - popupHeight);

    let speedX = (Math.random() < 0.5 ? -1 : 1) * (2 + Math.random() * 3);
    let speedY = (Math.random() < 0.5 ? -1 : 1) * (2 + Math.random() * 3);

    // 3. Tap this pop-up: play sound AND spawn another duplicate
    popup.addEventListener("click", (event) => {
      event.stopPropagation();

      popupSound.currentTime = 0;
      popupSound.play().catch((error) => {
        console.log("Pop-up sound failed:", error);
      });

      spawnPopup(); // Duplicates the pop-up
    });

    // 4. Independent bounce loop for this specific pop-up
    function animate() {
      const screenWidth = window.innerWidth;
      const screenHeight = window.innerHeight;
      const currentWidth = popup.offsetWidth;
      const currentHeight = popup.offsetHeight;

      posX += speedX;
      posY += speedY;

      if (posX + currentWidth >= screenWidth) {
        posX = screenWidth - currentWidth;
        speedX = -speedX;
      } else if (posX <= 0) {
        posX = 0;
        speedX = -speedX;
      }

      if (posY + currentHeight >= screenHeight) {
        posY = screenHeight - currentHeight;
        speedY = -speedY;
      } else if (posY <= 0) {
        posY = 0;
        speedY = -speedY;
      }

      popup.style.left = posX + "px";
      popup.style.top = posY + "px";

      requestAnimationFrame(animate);
    }

    animate();
  }

  // --- 1. TAP MIDDLE PICTURE: SPAWN A POP-UP ---
  centerPicture.addEventListener("click", (event) => {
    event.stopPropagation();
    spawnPopup();
  });

  // --- 2. TAP BACKGROUND: START BG MUSIC & DUPLICATE TAB ---
  document.addEventListener("click", () => {
    if (bgMusic && bgMusic.paused) {
      bgMusic.play().catch(() => {});
    }

    window.open(window.location.href, "_blank");
  });
});