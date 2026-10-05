package com.Gims.Maitre.SoksitaLtd.Services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class PlayerSleepReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("PlayerPref", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (sharedPreferences.getBoolean("isTimerOn", false)) {
            editorEdit.putBoolean("isTimerOn", false);
            editorEdit.putLong("sleepTime", 0L);
            editorEdit.putInt("sleepIndex", 0);
            editorEdit.apply();
        }
        context.stopService(new Intent(context, (Class<?>) PlayerService.class));
    }
}
