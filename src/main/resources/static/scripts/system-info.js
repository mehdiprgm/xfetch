async function createCardHeader(endpoint) {
    const response = await fetch(endpoint);

    if (!response.ok) {
        throw new Error(`Failed to retrieve information from ${endpoint}`);
    }

    const data = await response.json();

    const card = document.createElement("div");
    card.className = "card";

    const title = document.createElement("div");
    title.className = "card__title";

    const header = document.createElement("div");
    header.className = "card__title__header";

    const icon = document.createElement("img");
    icon.className = "card__icon";
    icon.src = "images/icons/" + data.iconName + ".svg";
    icon.alt = data.titleName;

    const heading = document.createElement("p");
    heading.textContent = data.titleName;

    header.append(icon, heading);

    const copyButton = document.createElement("button");
    copyButton.className = "card__title-btn";

    const copyIcon = document.createElement("img");
    const currentTheme = document.documentElement.classList.contains("dark-theme")
        ? "dark"
        : "light";

    copyIcon.className = "card__copy-icon";
    copyIcon.src = `images/icons/${currentTheme === "dark" ? "light" : "dark"}/ic_copy.svg`;
    copyIcon.alt = "copy";

    copyButton.appendChild(copyIcon);

    title.append(header, copyButton);
    card.appendChild(title);

    return { card, data };
}

function createInfoTable(rows) {
    const content = document.createElement("div");
    content.className = "card__content";

    const table = document.createElement("table");
    table.className = "info-table";

    const tbody = document.createElement("tbody");

    for (const [label, value] of rows) {
        const tr = document.createElement("tr");

        const tdLabel = document.createElement("td");
        tdLabel.textContent = label;

        const tdValue = document.createElement("td");
        tdValue.textContent = value ?? "Unknown";

        tr.append(tdLabel, tdValue);
        tbody.appendChild(tr);
    }

    table.appendChild(tbody);
    content.appendChild(table);

    return content;
}

async function loadInformationCard(endpoint, containerId, fields) {
    try {
        const { card, data } = await createCardHeader(endpoint);

        const rows = fields.map(([label, key]) => [
            label,
            data[key]
        ]);

        const content = createInfoTable(rows);

        card.appendChild(content);

        document
            .getElementById(containerId)
            .replaceChildren(card);

    } catch (error) {
        console.error(error);
    }
}

async function loadSystemInformation() {
    await loadInformationCard("/sys/info", "system-information", [
        ["OS", "name"],
        ["Architecture", "architecture"],
        ["Kernel", "kernel"],
        ["Host name", "hostName"],
        ["Username", "username"],
        ["Home directory", "homeDirectory"],
        ["Language", "language"],
        ["Shell", "shell"],
        ["Uptime", "uptime"]
    ]);
}

async function loadCpuInformation() {
    await loadInformationCard("/sys/cpu", "cpu-information", [
        ["Name", "name"],
        ["Vendor", "vendor"],
        ["Model", "model"],
        ["Stepping", "stepping"],
        ["Processor id", "processorId"],
        ["Micro architecture", "microArchitecture"],
        ["Physical cores", "physicalCores"],
        ["Logical cores", "logicalCores"]
    ]);
}

async function loadGpuInformation() {
    await loadInformationCard("/sys/gpu", "gpu-information", [
        ["Name", "name"],
        ["Vendor id", "vendorId"],
        ["Device id", "deviceId"],
        ["Version info", "versionInfo"],
        ["VRAM", "vram"]
    ]);
}

async function loadNetworkInformation() {
    await loadInformationCard("/sys/network", "network-information", [
        ["Name", "name"],
        ["Description", "description"],
        ["Bytes received", "bytesReceived"],
        ["Bytes Sent", "bytesSent"],
        ["Collisions", "collisions"],
        ["Mac address", "macAddress"],
        ["MTU", "mtu"],
        ["Speed", "speed"],
        ["Connection", "connection"]
    ]);
}

async function loadMemoryInformation() {
    await loadInformationCard("/sys/memory", "memory-information", [
        ["Total space", "totalSpace"],
        ["Free space", "freeSpace"],
        ["Swap total space", "swapTotalSpace"],
        ["Swap free space", "swapFreeSpace"]
    ]);
}

async function loadMotherboardInformation() {
    await loadInformationCard("/sys/motherboard", "motherboard-information", [
        ["Manufacturer", "manufacturer"],
        ["Model version", "modelVersion"],
        ["Serial number", "serialNumber"]
    ]);
}

document.addEventListener("DOMContentLoaded", () => {
    loadSystemInformation();
    loadCpuInformation();
    loadGpuInformation();
    loadNetworkInformation();
    loadMemoryInformation();
    loadMotherboardInformation();
});