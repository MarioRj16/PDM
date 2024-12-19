package pdm.chimp.ui.screens.authentication

fun checkLoginInput(username: String, password: String) {
    isEmptyField(username)
    isEmptyField(password)
}


fun checkSignUpInput(username: String, password: String, invitationCode: String) {
    isEmptyField(username)
    isEmptyField(password)
    isEmptyField(invitationCode)
}

private fun isEmptyField(field: String) {
    if (field.isEmpty() || field.isBlank())
        throw IllegalArgumentException("field must not be empty.")
}
