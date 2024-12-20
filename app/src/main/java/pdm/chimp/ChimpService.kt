package pdm.chimp


import okhttp3.OkHttpClient
import pdm.chimp.domain.PreferencesRepository
import pdm.chimp.domain.service.UserService
import pdm.chimp.http.services.APIChannelService
import pdm.chimp.http.services.APIUserService
import pdm.chimp.http.utils.ApiConnection

class ChimpService(
    apiConnection: ApiConnection,
    preferencesRepository: PreferencesRepository
) {
    val userService = APIUserService(apiConnection)
    val channelService = APIChannelService(apiConnection, preferencesRepository)
}