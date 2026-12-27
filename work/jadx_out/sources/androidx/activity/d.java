package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import androidx.media.j;

/* loaded from: classes.dex */
public final class d extends androidx.activity.result.f {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f4805i;

    public d(ComponentActivity componentActivity) {
        this.f4805i = componentActivity;
    }

    @Override // androidx.activity.result.f
    public final void b(int i6, e2.e eVar, Intent intent) {
        Bundle bundle;
        int i7;
        ComponentActivity componentActivity = this.f4805i;
        j v5 = eVar.v(componentActivity, intent);
        if (v5 != null) {
            new Handler(Looper.getMainLooper()).post(new D.b(this, i6, v5, 2));
            return;
        }
        Intent l2 = eVar.l(componentActivity, intent);
        if (l2.getExtras() != null && l2.getExtras().getClassLoader() == null) {
            l2.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (l2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = l2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            l2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(l2.getAction())) {
            String[] stringArrayExtra = l2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            i.E(componentActivity, stringArrayExtra, i6);
            return;
        }
        if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(l2.getAction())) {
            androidx.activity.result.g gVar = (androidx.activity.result.g) l2.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i7 = i6;
                try {
                    componentActivity.startIntentSenderForResult(gVar.f4831k, i7, gVar.f4832l, gVar.f4833m, gVar.f4834n, 0, bundle2);
                } catch (IntentSender.SendIntentException e) {
                    e = e;
                    new Handler(Looper.getMainLooper()).post(new D.b(this, i7, e, 3));
                }
            } catch (IntentSender.SendIntentException e4) {
                e = e4;
                i7 = i6;
            }
        } else {
            componentActivity.startActivityForResult(l2, i6, bundle2);
        }
    }
}
