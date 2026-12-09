package id.meowku.meowther

import android.app.Application
import id.meowku.meowther.background.Notifier
import id.meowku.meowther.background.Sync

class StratusApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Notifier.createChannels(this)
        Sync.schedule(this)
    }
}
