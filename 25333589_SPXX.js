document.addEventListener("DOMContentLoaded", () => {
  const crustOut = document.querySelector('td.display-cell[data-for="crust"]');
  const crustRadios = document.querySelectorAll('input[name="crust"]');

  const updateCrust = () => {
    const checked = document.querySelector('input[name="crust"]:checked');
    if (checked) {
      const label = checked.closest("label");
      const text = label ? label.textContent.trim() : checked.value;
      crustOut.textContent = text;
    } else {
      crustOut.textContent = "";
    }
  };
  crustRadios.forEach(r => r.addEventListener("change", updateCrust));
  updateCrust();

  const nameInput = document.getElementById("name");
  const nameOut = document.querySelector('td.display-cell[data-for="name"]');
  if (nameInput && nameOut) {
    const sync = () => (nameOut.textContent = nameInput.value.trim());
    nameInput.addEventListener("input", sync);
    sync();
  }

  const toppingInputs = document.querySelectorAll('input[name="toppings"]');
  const toppingsOut = document.querySelector('td.display-cell[data-for="toppings"]');
  if (toppingInputs.length && toppingsOut) {
    const sync = () => {
      const list = Array.from(toppingInputs)
        .filter(i => i.checked)
        .map(i => (i.closest("label")?.textContent || i.value).trim());
      toppingsOut.textContent = list.join("、");
    };
    toppingInputs.forEach(i => i.addEventListener("change", sync));
    sync();
  }

  const sauceSelect = document.getElementById("sauce");
  const sauceOut = document.querySelector('td.display-cell[data-for="sauce"]');
  if (sauceSelect && sauceOut) {
    const sync = () => {
      const text = sauceSelect.options[sauceSelect.selectedIndex]?.text || "";
      sauceOut.textContent = sauceSelect.value ? text : "";
    };
    sauceSelect.addEventListener("change", sync);
    sync();
  }

  const comment = document.getElementById("comment");
  const commentOut = document.querySelector('td.display-cell[data-for="comment"]');
  if (comment && commentOut) {
    const sync = () => (commentOut.textContent = comment.value.trim());
    comment.addEventListener("input", sync);
    sync();
  }

  const submitBtn = document.getElementById("submitBtn");

  function validate() {
    const nameOk = nameInput?.value.trim().length > 0;
    const crustOk = !!document.querySelector('input[name="crust"]:checked');
    const toppingsOk = Array.from(toppingInputs).some(i => i.checked); // 1つ以上
    const sauceOk = !!sauceSelect?.value; // 空値でない
    const commentOk = comment?.value.trim().length > 0;

    const allOk = nameOk && crustOk && toppingsOk && sauceOk && commentOk;
    submitBtn.disabled = !allOk;
    submitBtn.setAttribute("aria-disabled", String(!allOk));
  }

  nameInput?.addEventListener("input", validate);
  crustRadios.forEach(r => r.addEventListener("change", validate));
  toppingInputs.forEach(i => i.addEventListener("change", validate));
  sauceSelect?.addEventListener("change", validate);
  comment?.addEventListener("input", validate);

  validate();

  const form = document.querySelector("form");
  form?.addEventListener("submit", (e) => {
    if (submitBtn.disabled) {
      e.preventDefault();
    }
  });
});