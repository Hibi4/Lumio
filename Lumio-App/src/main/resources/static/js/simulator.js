console.log("test");

let lastResult = null;

async function runSimulatation(deviceId) {
    try {
        const response = await fetch('/api/simulation/simulate/' + deviceId);

        if (!response.ok) {
            throw new Error("Device de l'appareil n'est pas juste");
        }

        const result = await response.json();
        console.log(result);
        lastResult = result;
        document.getElementById("best-time").textContent = `${lastResult.optimalStarthour} hour — ${lastResult.Endhour} hour`;
        document.getElementById("worst-time").textContent = `${lastResult.worstcost}`;
        document.getElementById("saving").textContent = `${lastResult.savingsInEuros} euros - ${lastResult.savingsInEuros.savingsPercentage} %`;
        document.getElementById("green-percentage").textContent = `${lastResult.greenEnergyPercentage}`;
    } catch (error) {
        console.log(error.message);
        document.getElementById("simulation-message").innerHTML = error.message;
    }
}

async function loadDevices() {

    try {
        const response = await fetch('/api/devices/usedDevices');

        if (!response.ok) {
            throw new Error(`Erreur HTTP : ${response.status}`);
        }

        const devices = await response.json();

        console.log(devices);
        const list = document.getElementById("devices-list");
        list.innerHTML = '';

        for (const device of devices) {
            const button = document.createElement('button');
            button.type = 'button';
            button.id = device.id;
            button.classList.add('device-btn');
            button.textContent = `${device.name} — ${device.icon}`;

            // button.textContent = `${device.name} — ${device.powerKwh} kWh — ${device.duration}`;

            button.addEventListener('click', (event) => {
                console.log('Appareil sélectionné :', device);
                console.log("Id du bouton : ", event.currentTarget.id);
                runSimulatation(event.currentTarget.id);
                // place ici ta logique (ex. sélectionner l'appareil, l'ajouter à un calcul…)
            });

            list.appendChild(button);
        }

    } catch (error) {
        console.log(error.message);
        document.getElementById("simulation-message").innerHTML = error.message;
    }
}

loadDevices();
// runSimulatation(1);