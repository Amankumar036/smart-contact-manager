console.log("script loded...")

let currentTheme=getTheme();



// function changeTheme(){
//     document.querySelector("html").classList.add(currentTheme);
    
//     const changeThemeButton=document.querySelector("#theme-toggle");
//     changeThemeButton.addEventListener("click",(event)=>{
//         const oldTheme=currentTheme;
//         console.log("changing..")

//         if(currentTheme==="dark"){
//             currentTheme="light"
//         }else{
//            currentTheme="dark"
//         }
//         setTheme(currentTheme);
//         document.querySelector("html").classList.remove(oldTheme);
//         document.querySelector("html").classList.add(currentTheme);

//         changeThemeButton.innerHTML =
//     currentTheme == "light"
//     ? '<i class="fa-solid fa-moon px-2"></i>Dark'
//     : '<i class="fa-solid fa-circle-half-stroke px-2"></i>Light';
//     })
// }

function changeTheme(){

    document.querySelector("html").classList.add(currentTheme);

    const changeThemeButton = document.querySelector("#theme-toggle");

    /* ADD THIS PART */
    changeThemeButton.innerHTML =
        currentTheme == "light"
        ? '<i class="fa-solid fa-moon px-2"></i>Dark'
        : '<i class="fa-solid fa-circle-half-stroke px-2"></i>Light';


    changeThemeButton.addEventListener("click",(event)=>{
        const oldTheme = currentTheme;

        if(currentTheme === "dark"){
            currentTheme = "light";
        }else{
            currentTheme = "dark";
        }

        setTheme(currentTheme);

        document.querySelector("html").classList.remove(oldTheme);
        document.querySelector("html").classList.add(currentTheme);

        changeThemeButton.innerHTML =
            currentTheme == "light"
            ? '<i class="fa-solid fa-moon px-2"></i>Dark'
            : '<i class="fa-solid fa-circle-half-stroke px-2"></i>Light';
    })
}

changeTheme();
function setTheme(theme){
    localStorage.setItem("theme",theme);
}

function getTheme(){
    let theme=localStorage.getItem("theme");
    return theme ? theme:"light";
}