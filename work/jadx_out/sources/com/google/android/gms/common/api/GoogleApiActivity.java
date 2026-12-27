package com.google.android.gms.common.api;

import T1.b;
import T1.e;
import V1.C0135d;
import W1.w;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.internal.ads.Xs;

@KeepName
/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f7096l = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f7097k = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f7097k = 0;
            setResult(i7, intent);
            if (booleanExtra) {
                C0135d g = C0135d.g(this);
                if (i7 != -1) {
                    if (i7 == 0) {
                        g.h(new b(13, null), getIntent().getIntExtra("failing_client_id", -1));
                    }
                } else {
                    Xs xs = g.f3702x;
                    xs.sendMessage(xs.obtainMessage(3));
                }
            }
        } else if (i6 == 2) {
            this.f7097k = 0;
            setResult(i7, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f7097k = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        GoogleApiActivity googleApiActivity;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f7097k = bundle.getInt("resolution");
        }
        if (this.f7097k != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get("error_code");
            if (pendingIntent == null && num == null) {
                finish();
                return;
            }
            if (pendingIntent != null) {
                try {
                    googleApiActivity = this;
                    try {
                        googleApiActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        googleApiActivity.f7097k = 1;
                    } catch (ActivityNotFoundException unused) {
                        if (extras.getBoolean("notify_manager", true)) {
                            C0135d.g(this).h(new b(22, null), getIntent().getIntExtra("failing_client_id", -1));
                        } else {
                            String obj = pendingIntent.toString();
                            StringBuilder sb = new StringBuilder(obj.length() + 36);
                            sb.append("Activity not found while launching ");
                            sb.append(obj);
                            sb.append(".");
                            String sb2 = sb.toString();
                            if (Build.FINGERPRINT.contains("generic")) {
                                sb2.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                            }
                        }
                        googleApiActivity.f7097k = 1;
                        finish();
                    } catch (IntentSender.SendIntentException unused2) {
                        finish();
                    }
                } catch (ActivityNotFoundException unused3) {
                    googleApiActivity = this;
                } catch (IntentSender.SendIntentException unused4) {
                }
            } else {
                w.e(num);
                e.f3187d.d(this, num.intValue(), this);
                this.f7097k = 1;
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f7097k);
        super.onSaveInstanceState(bundle);
    }
}
