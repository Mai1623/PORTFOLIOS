document.addEventListener("click", async (event) => {
    const button = event.target.closest("a[download]");
    if (!button || button.dataset.generatedDownload) return;

    event.preventDefault();
    const filename = button.download || button.href.split("/").pop();

    try {
        const response = await fetch(button.href);
        if (!response.ok) throw new Error("No se pudo leer el archivo");

        const blobUrl = URL.createObjectURL(await response.blob());
        const link = document.createElement("a");
        link.href = blobUrl;
        link.download = filename;
        link.dataset.generatedDownload = "true";
        document.body.appendChild(link);
        link.click();
        link.remove();
        setTimeout(() => URL.revokeObjectURL(blobUrl), 1000);
    } catch {
        const link = document.createElement("a");
        link.href = button.href;
        link.download = filename;
        link.dataset.generatedDownload = "true";
        document.body.appendChild(link);
        link.click();
        link.remove();
    }
});
