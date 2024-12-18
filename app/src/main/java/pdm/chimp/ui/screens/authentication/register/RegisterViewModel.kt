package pdm.chimp.ui.screens.authentication.register

import pdm.chimp.ChimpService
import pdm.chimp.ui.screens.ChimpViewModel
import pdm.chimp.ui.screens.authentication.AuthenticationViewModel

class RegisterViewModel(
        //private val sessionManager: SessionManager,
        private val chimpService: ChimpService,
):AuthenticationViewModel(chimpService) {

        fun register(username: String, password: String,passwordConfirmation:String,invitationToken:String) {
           //todo(
        }
}