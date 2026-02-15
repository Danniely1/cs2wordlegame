const skinList = document.getElementById('skinlistOptions');

$.get("/AllSkinNames", function(skinNames) {
    skinNames.forEach(function(skin) {
        const option = document.createElement('option');
        option.value = skin;
        skinList.appendChild(option);
    });
});

const makeGuess = async function()
{
    const selectedSkin = document.getElementById("skinList");

    let skin;

    await $.get(`/Skins/name/${selectedSkin.value}`, function(result) {
        if (result)
        {
            //$("invalidSkinError").setAttribute("hidden", "true");
            skin = result;
        }
    });

    if (skin)
    {
        $.get(`/Guess/${skin.skinName}`, function(result) {
            const res = document.createElement('div');
            res.classList.add('row');

            const nameCol = document.createElement('div');
            nameCol.classList = 'col border border-2';
            nameCol.innerText = skin.skinName;
            res.appendChild(nameCol);

            const rarityCol = document.createElement('div');
            rarityCol.classList = 'col border border-2';
            rarityCol.innerText = skin.rarity;
            rarityCol.classList.add(getBackgroundColor(result.Rarity));
            res.appendChild(rarityCol);

            const collectionCol = document.createElement('div');
            collectionCol.classList = 'col border border-2';
            collectionCol.innerText = skin.collection;
            collectionCol.classList.add(getBackgroundColor(result.Collection));
            res.appendChild(collectionCol);

            const weaponCol = document.createElement('div');
            weaponCol.classList = 'col border border-2';
            weaponCol.innerText = skin.weapon;
            weaponCol.classList.add(getBackgroundColor(result.Weapon));
            res.appendChild(weaponCol);

            const colorsCol = document.createElement('div');
            colorsCol.classList = 'col border border-2';
            for (const color of skin.colors)
            {
                colorsCol.innerText += color + '\t';
            }
            colorsCol.classList.add(getBackgroundColor(result.Colors));
            res.appendChild(colorsCol);

            const table = document.getElementById("resultsTable");

            table.appendChild(res);

        });
    }
    else
    {
        //$("invalidSkinError").setAttribute("hidden", "false");
    }
}

const getBackgroundColor = function (color)
{
    let colorClass;
    switch (color) {
        case "Green":
            colorClass = "bg-success";
            break;
        case "Yellow":
            colorClass = "bg-warning";
            break;
        case "Red":
            colorClass = "bg-danger";
            break;
    }

    return colorClass;

}