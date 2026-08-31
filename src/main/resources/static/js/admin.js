console.log("admin js");

// document.querySelector("#image_file_input")
//     .addEventListener("change",function(event){
//         let file=event.target.file[0];
//         let reader=new FileReader();
//         reader.onload=function(){
//             document.querySelector("#upload_image_preview")
//             .setAttribute("src",reader.result);
//         };
//         reader.readAsDataURL(file);
//     });


document.getElementById("image_file_input")
  .addEventListener("change", function (event) {

    const files = event.target.files;

    if (!files || files.length === 0) {
        console.log("No file selected");
        return;
    }

    const file = files[0];

    const preview = document.getElementById("upload_image_preview");
    preview.src = URL.createObjectURL(file);
});