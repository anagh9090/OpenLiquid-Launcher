package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import m3.C1956d;
import p.BinderC1995c;
import p.BinderC1997e;
import p.C1998f;

/* loaded from: classes.dex */
public final class FC implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public Context f8157a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f8158b;

    public FC(C7 c7) {
        this.f8158b = new WeakReference(c7);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [a.c, java.lang.Object] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a.d dVar;
        C1956d c1956d;
        if (this.f8157a != null) {
            int i6 = BinderC1997e.f23385l;
            if (iBinder == null) {
                dVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.d)) {
                    dVar = (a.d) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.f4518k = iBinder;
                    dVar = obj;
                }
            }
            C1998f c1998f = new C1998f(dVar, componentName);
            C7 c7 = (C7) this.f8158b.get();
            if (c7 != null) {
                c7.f7443b = c1998f;
                try {
                    dVar.l3();
                } catch (RemoteException unused) {
                }
                g2.e eVar = c7.f7445d;
                if (eVar != null) {
                    C7 c72 = (C7) eVar.f21498m;
                    C1998f c1998f2 = c72.f7443b;
                    if (c1998f2 == null) {
                        c72.f7442a = null;
                    } else if (c72.f7442a == null) {
                        BinderC1995c binderC1995c = new BinderC1995c(null);
                        a.d dVar2 = c1998f2.f23387a;
                        if (dVar2.X2(binderC1995c)) {
                            c1956d = new C1956d(dVar2, binderC1995c, c1998f2.f23388b);
                            c72.f7442a = c1956d;
                        }
                        c1956d = null;
                        c72.f7442a = c1956d;
                    }
                    C1956d c1956d2 = c72.f7442a;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (c1956d2 != null) {
                        intent.setPackage(((ComponentName) c1956d2.f22835o).getPackageName());
                        BinderC1995c binderC1995c2 = (BinderC1995c) c1956d2.f22834n;
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", binderC1995c2);
                        intent.putExtras(bundle);
                    }
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle2);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.putExtras(new Bundle());
                    intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                    Context context = (Context) eVar.f21497l;
                    intent.setPackage(At.g(context));
                    intent.setData((Uri) eVar.f21499n);
                    context.startActivity(intent, null);
                    Activity activity = (Activity) context;
                    FC fc = c72.f7444c;
                    if (fc != null) {
                        activity.unbindService(fc);
                        c72.f7443b = null;
                        c72.f7442a = null;
                        c72.f7444c = null;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C7 c7 = (C7) this.f8158b.get();
        if (c7 != null) {
            c7.f7443b = null;
            c7.f7442a = null;
        }
    }
}
