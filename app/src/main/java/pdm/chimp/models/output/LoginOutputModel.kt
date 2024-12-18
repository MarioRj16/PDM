package pdm.chimp.models.output

data class LoginOutputModel(
    val token: String,
    val expiration: String,
)