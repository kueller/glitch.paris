package com.glitch.rest.web

import com.glitch.model.NightImage
import com.glitch.model.Substance
import org.http4k.core.Request

data class NightModel(val images: List<NightImage>) : BasicViewModel()

data class LoginRedirectModel(val returnUri: String) : BasicViewModel()

data class SubstanceModel(val substances: List<Substance>) : BasicViewModel()

val hello: HTMLPrepare = { _: Request -> BasicViewModel() }

val night: HTMLPrepare = { _: Request ->
    val images = NightImage.getAll()
    NightModel(images)
}

val login: HTMLPrepare = { request: Request ->
    LoginRedirectModel(request.query("return") ?: "")
}

val substance: HTMLPrepare = { _: Request ->
    val substances = Substance.getAll()
    SubstanceModel(substances)
}