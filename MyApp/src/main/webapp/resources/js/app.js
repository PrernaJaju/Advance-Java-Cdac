function validate(){
	if(document.regForm.txtFirstName.value==""){
		alert("Enter first name!")
		return false;
	}
	
	if((document.regForm.gender[0].checked==false)&&
	(document.regForm.gender[0].checked==false)){
		alert("Enter your gender !")
		return false;
	}
	if(document.regForm.terms.checked==false){
		alert("Agree terms and conditions!")
		return false;
	}
	
	if(document.regForm.age.selectedIndex==0){
		alert("Please enter your age group!!")
		return false;
	}
	
}