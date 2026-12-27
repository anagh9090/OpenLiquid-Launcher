package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;

/* renamed from: com.luutinhit.launcherios.activity.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1682e implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20051k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f20052l;

    public /* synthetic */ ViewOnClickListenerC1682e(BaseActivity baseActivity, int i6) {
        this.f20051k = i6;
        this.f20052l = baseActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseActivity baseActivity = this.f20052l;
        switch (this.f20051k) {
            case 0:
                int i6 = BaseActivity.f19691J;
                baseActivity.onBackPressed();
                return;
            case 1:
                int i7 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = (IconChangeActivity) baseActivity;
                com.bumptech.glide.d.T(iconChangeActivity, R.string.reset_all_confirm_title, R.string.reset_all_confirm_message, android.R.string.cancel, R.string.reset_all, true, new T(1, iconChangeActivity), null);
                return;
            default:
                StatusBarAndNotificationActivity statusBarAndNotificationActivity = (StatusBarAndNotificationActivity) baseActivity;
                boolean isChecked = statusBarAndNotificationActivity.f19929P.isChecked();
                try {
                    SharedPreferences.Editor edit = statusBarAndNotificationActivity.f19932S.edit();
                    edit.putBoolean("hide_navigation", isChecked);
                    edit.apply();
                } catch (Throwable th) {
                    th.getMessage();
                }
                f3.D(statusBarAndNotificationActivity);
                return;
        }
    }
}
