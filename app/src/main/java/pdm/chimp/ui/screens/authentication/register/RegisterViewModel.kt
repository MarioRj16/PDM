package pdm.chimp.ui.screens.authentication.register

import pdm.chimp.ChimpService
import pdm.chimp.ui.screens.ChimpViewModel

class RegisterViewModel(
        //private val sessionManager: SessionManager,
        private val chimpService: ChimpService,
):ChimpViewModel() {

        fun register(username: String, password: String,passwordConfirmation:String,invitationToken:String) {
           //todo(
        }
}