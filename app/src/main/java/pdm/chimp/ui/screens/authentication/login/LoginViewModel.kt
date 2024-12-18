package pdm.chimp.ui.screens.authentication.login

import pdm.chimp.ChimpService
import pdm.chimp.ui.screens.ChimpViewModel
import pdm.chimp.ui.screens.authentication.AuthenticationViewModel

class LoginViewModel (
    //private val sessionManager: SessionManager,
    private val chimpService: ChimpService
):AuthenticationViewModel(chimpService) {

    fun login(username:String, password:String){
        //Todo()
    }



}