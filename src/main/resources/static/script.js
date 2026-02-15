const BASE_URL = "http://localhost:8080/api/date";

function formatDate(y, m, d) {
    return `${y}-${String(m).padStart(2, "0")}-${String(d).padStart(2, "0")}`;
}

async function convertBsToAd() {
    const payload = {
        year: parseInt(document.getElementById("bsYear").value),
        month: parseInt(document.getElementById("bsMonth").value),
        day: parseInt(document.getElementById("bsDay").value)
    };

    try {
        const response = await fetch(`${BASE_URL}/bs-to-ad`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        const data = await response.json();

        const y = data.data.toYear;
        const m = data.data.toMonth;
        const d = data.data.toDay;

        document.getElementById("adResult").value = formatDate(y, m, d) + " AD";
    } catch (error) {
        document.getElementById("adResult").value = "Error";
    }
}

async function convertAdToBs() {
    const payload = {
        year: parseInt(document.getElementById("adYear").value),
        month: parseInt(document.getElementById("adMonth").value),
        day: parseInt(document.getElementById("adDay").value)
    };

    try {
        const response = await fetch(`${BASE_URL}/ad-to-bs`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        const data = await response.json();

        const y = data.data.toYear;
        const m = data.data.toMonth;
        const d = data.data.toDay;

        document.getElementById("bsResult").value = formatDate(y, m, d) + " BS";

    } catch (error) {
        document.getElementById("bsResult").value = "Error";
    }
}
