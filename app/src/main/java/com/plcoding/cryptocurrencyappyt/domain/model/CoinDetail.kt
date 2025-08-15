package com.plcoding.cryptocurrencyappyt.domain.model

import com.plcoding.cryptocurrencyappyt.data.remote.dto.Tag
import com.plcoding.cryptocurrencyappyt.data.remote.dto.TeamMember
import com.plcoding.cryptocurrencyappyt.data.remote.dto.Whitepaper

data class CoinDetail (
        val description: String? = "",
        val id: String? = "",
        val name: String? = "",
        val symbol: String? = "",
        val rank: Int? = 0,
        val isActive: Boolean? = false,
        val tags: List<String> = listOf(),
        val team: List<TeamMember> = listOf(),
        val type: String? = "",
        val whitepaper: Whitepaper? = Whitepaper()

//        val developmentStatus: String? = "",
//        val firstDataAt: String? = "",
//        val hardwareWallet: Boolean? = false,
//        val hashAlgorithm: String? = "",
//        val isNew: Boolean? = false,
//        val lastDataAt: String? = "",
//        val links: Links? = Links(),
//        val linksExtended: List<LinksExtended?>? = listOf(),
//        val logo: String? = "",
//        val message: String? = "",
//        val openSource: Boolean? = false,
//        val orgStructure: String? = "",
//        val proofType: String? = "",
//        val startedAt: String? = "",

)