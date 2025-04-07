package com.datnguyen.a76.mealideal.core.data.db

import app.cash.sqldelight.db.SqlDriver
import com.datnguyen.a76.db.AppDatabase

class LocalDatabase (
    private val databaseDriver: DatabaseDriver
) {

    private val database = AppDatabase(databaseDriver.createDriver())
    private val dbQuery = database.appDatabaseQueries


    fun getAllLaunches(): List<RocketLaunch> {
        return dbQuery.selectAllLaunchesInfo(::mapLaunchSelecting).executeAsList()
    }

    fun clearAndCreateLaunches(launches: List<RocketLaunch>) {
        dbQuery.transaction {
            dbQuery.removeAllLaunches()
            launches.forEach { launch ->
                dbQuery.insertLaunch(
                    flightNumber = launch.flightNumber.toLong(),
                    missionName = launch.missionName,
                    details = launch.details,
                    launchSuccess = launch.launchSuccess ?: false,
                    patchUrlSmall = launch.links.patch?.small,
                    patchUrlLarge = launch.links.patch?.large,
                    articleUrl = launch.links.article,
                    launchDate = null,
                    isBookmarked = false
                )
            }
        }
    }

    private fun mapLaunchSelecting(
        flightNumber: Long,
        missionName: String,
        details: String?,
        launchSuccess: Boolean?,
        patchUrlSmall: String?,
        patchUrlLarge: String?,
        articleUrl: String?,
        launchDate: Long?,
        isBookmarked: Boolean?,
    ): RocketLaunch {
        return RocketLaunch(
            flightNumber = flightNumber.toInt(),
            missionName = missionName,
            details = details,
            launchSuccess = launchSuccess,
            links = Links(
                patch = Patch(
                    small = patchUrlSmall,
                    large = patchUrlLarge
                ),
                article = articleUrl
            )
        )
    }

}