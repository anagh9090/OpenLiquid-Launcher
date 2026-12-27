package com.google.android.gms.ads;

import B1.C0007b;
import B1.C0031n;
import B1.C0035p;
import E1.k;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.InterfaceC0262Cb;
import d2.b;

/* loaded from: classes.dex */
public final class AdActivity extends Activity {

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0262Cb f6922k;

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.c2(i6, i7, intent);
            }
        } catch (Exception e) {
            k.i("#007 Could not call remote method.", e);
        }
        super.onActivityResult(i6, i7, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                if (!interfaceC0262Cb.t2()) {
                    return;
                }
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
        super.onBackPressed();
        try {
            InterfaceC0262Cb interfaceC0262Cb2 = this.f6922k;
            if (interfaceC0262Cb2 != null) {
                interfaceC0262Cb2.d();
            }
        } catch (RemoteException e4) {
            k.i("#007 Could not call remote method.", e4);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.x0(new b(configuration));
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0031n c0031n = C0035p.f435f.f437b;
        c0031n.getClass();
        C0007b c0007b = new C0007b(c0031n, this);
        Intent intent = getIntent();
        boolean z5 = false;
        if (!intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            k.e("useClientJar flag not found in activity intent extras.");
        } else {
            z5 = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        }
        InterfaceC0262Cb interfaceC0262Cb = (InterfaceC0262Cb) c0007b.d(this, z5);
        this.f6922k = interfaceC0262Cb;
        if (interfaceC0262Cb != null) {
            try {
                interfaceC0262Cb.E0(bundle);
                return;
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
                finish();
                return;
            }
        }
        k.i("#007 Could not call remote method.", null);
        finish();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.o();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.n();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.L2(i6, strArr, iArr);
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.u();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.s();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.f1(bundle);
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.w();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.t();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
            if (interfaceC0262Cb != null) {
                interfaceC0262Cb.A();
            }
        } catch (RemoteException e) {
            k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i6) {
        super.setContentView(i6);
        InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
        if (interfaceC0262Cb != null) {
            try {
                interfaceC0262Cb.z();
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
        if (interfaceC0262Cb != null) {
            try {
                interfaceC0262Cb.z();
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        InterfaceC0262Cb interfaceC0262Cb = this.f6922k;
        if (interfaceC0262Cb != null) {
            try {
                interfaceC0262Cb.z();
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }
}
