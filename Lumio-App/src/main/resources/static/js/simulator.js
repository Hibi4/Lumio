console.log("test");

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
        button.classList.add('device-btn');
        button.textContent = `${device.name} — ${device.icon}`;
        
        // button.textContent = `${device.name} — ${device.powerKwh} kWh — ${device.duration}`;


        button.addEventListener('click', () => {
            console.log('Appareil sélectionné :', device);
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