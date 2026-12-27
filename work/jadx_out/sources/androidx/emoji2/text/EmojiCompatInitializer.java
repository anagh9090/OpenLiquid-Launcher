package androidx.emoji2.text;

import D3.u;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.InterfaceC0201d;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.t;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import z0.C2264a;
import z0.InterfaceC2265b;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC2265b {
    @Override // z0.InterfaceC2265b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.emoji2.text.e, androidx.emoji2.text.o] */
    @Override // z0.InterfaceC2265b
    public final Object b(Context context) {
        ?? eVar = new e(new j(context));
        eVar.f5955a = 1;
        if (h.f5959j == null) {
            synchronized (h.f5958i) {
                try {
                    if (h.f5959j == null) {
                        h.f5959j = new h(eVar);
                    }
                } finally {
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        C2264a c6 = C2264a.c(context);
        c6.getClass();
        synchronized (C2264a.e) {
            try {
                obj = c6.f25148a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c6.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final t u4 = ((androidx.lifecycle.r) obj).u();
        u4.a(new InterfaceC0201d() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.InterfaceC0201d
            public final void onResume() {
                Handler handler;
                EmojiCompatInitializer.this.getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = b.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new u(1), 500L);
                u4.f(this);
            }
        });
    }
}
