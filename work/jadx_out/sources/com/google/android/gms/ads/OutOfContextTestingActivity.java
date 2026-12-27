package com.google.android.gms.ads;

import B1.C0009c;
import B1.C0031n;
import B1.C0035p;
import B1.InterfaceC0034o0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.renderscript.R;
import d2.b;

/* loaded from: classes.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0031n c0031n = C0035p.f435f.f437b;
        BinderC1479ya binderC1479ya = new BinderC1479ya();
        c0031n.getClass();
        InterfaceC0034o0 interfaceC0034o0 = (InterfaceC0034o0) new C0009c(this, binderC1479ya).d(this, false);
        if (interfaceC0034o0 == null) {
            finish();
            return;
        }
        setContentView(R.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            interfaceC0034o0.G1(stringExtra, new b(this), new b(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
