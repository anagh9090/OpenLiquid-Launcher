package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.o5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028o5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0460b5 f13341r;

    /* renamed from: s, reason: collision with root package name */
    public final long f13342s;

    public C1028o5(X4 x42, C0677g4 c0677g4, int i6, ViewOnAttachStateChangeListenerC0460b5 viewOnAttachStateChangeListenerC0460b5) {
        super(x42, "1LUIVO6lhWmBJfHw9DMAIriIU/Yodc7yYpCjENKu6ENqSuhgH3MJrJCpj/jKq6Pa", "V8P78mWO+MxnWR283vMX+BSDXEvrm8XlQCYXMpvUe5w=", c0677g4, i6, 53);
        View view;
        this.f13341r = viewOnAttachStateChangeListenerC0460b5;
        if (viewOnAttachStateChangeListenerC0460b5 != null) {
            if (viewOnAttachStateChangeListenerC0460b5.f11435v <= -2) {
                WeakReference weakReference = viewOnAttachStateChangeListenerC0460b5.f11431r;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                if (view == null) {
                    viewOnAttachStateChangeListenerC0460b5.f11435v = -3L;
                }
            }
            this.f13342s = viewOnAttachStateChangeListenerC0460b5.f11435v;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        if (this.f13341r != null) {
            long longValue = ((Long) this.f13927o.invoke(null, Long.valueOf(this.f13342s))).longValue();
            C0677g4 c0677g4 = this.f13926n;
            c0677g4.e();
            C1115q4.M((C1115q4) c0677g4.f8546l, longValue);
        }
    }
}
