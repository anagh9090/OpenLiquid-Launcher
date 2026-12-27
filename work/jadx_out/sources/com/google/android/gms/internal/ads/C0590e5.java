package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.e5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0590e5 extends AbstractCallableC1159r5 {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11981r = 1;

    /* renamed from: s, reason: collision with root package name */
    public Object f11982s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f11983t;

    public C0590e5(X4 x42, C0677g4 c0677g4, int i6, Context context) {
        super(x42, "/W2ZEuHT/JiI5/Zhh6jV6ATrrvF8IBtmITl+4IJczntAr46Ow/LitCqqOR0RyWN9", "0yxvRSsGg+/BBPRqwe1F54W0T+vv1NRnE+jebtT36Vo=", c0677g4, i6, 31);
        this.f11982s = null;
        this.f11983t = context;
    }

    private final void c() {
        if (((View) this.f11983t) == null) {
            return;
        }
        Boolean bool = (Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14649p2);
        boolean booleanValue = bool.booleanValue();
        Object[] objArr = (Object[]) this.f13927o.invoke(null, (View) this.f11983t, (Activity) this.f11982s, bool);
        synchronized (this.f13926n) {
            try {
                C0677g4 c0677g4 = this.f13926n;
                long longValue = ((Long) objArr[0]).longValue();
                c0677g4.e();
                C1115q4.U((C1115q4) c0677g4.f8546l, longValue);
                C0677g4 c0677g42 = this.f13926n;
                long longValue2 = ((Long) objArr[1]).longValue();
                c0677g42.e();
                C1115q4.V((C1115q4) c0677g42.f8546l, longValue2);
                if (booleanValue) {
                    C0677g4 c0677g43 = this.f13926n;
                    String str = (String) objArr[2];
                    c0677g43.e();
                    C1115q4.W((C1115q4) c0677g43.f8546l, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        switch (this.f11981r) {
            case 0:
                c();
                return;
            default:
                C0677g4 c0677g4 = this.f13926n;
                c0677g4.e();
                C1115q4.M0((C1115q4) c0677g4.f8546l, -1L);
                C0677g4 c0677g42 = this.f13926n;
                c0677g42.e();
                C1115q4.N0((C1115q4) c0677g42.f8546l, -1L);
                Context context = (Context) this.f11983t;
                if (context == null) {
                    context = this.f13923k.f10899a;
                }
                if (((List) this.f11982s) == null) {
                    this.f11982s = (List) this.f13927o.invoke(null, context);
                }
                List list = (List) this.f11982s;
                if (list != null && list.size() == 2) {
                    synchronized (this.f13926n) {
                        C0677g4 c0677g43 = this.f13926n;
                        long longValue = ((Long) ((List) this.f11982s).get(0)).longValue();
                        c0677g43.e();
                        C1115q4.M0((C1115q4) c0677g43.f8546l, longValue);
                        C0677g4 c0677g44 = this.f13926n;
                        long longValue2 = ((Long) ((List) this.f11982s).get(1)).longValue();
                        c0677g44.e();
                        C1115q4.N0((C1115q4) c0677g44.f8546l, longValue2);
                    }
                    return;
                }
                return;
        }
    }

    public C0590e5(X4 x42, C0677g4 c0677g4, int i6, View view, Activity activity) {
        super(x42, "GC4CZUnPsyUcm5NrWw7C8gSktjb/gtBCDrSKBLlqImuOnQy7zHyo6XlIzkH3EMVH", "Kx8fghNUQq+sA+EfmK6qh0KjuKvw753ECuaCFV8szVM=", c0677g4, i6, 62);
        this.f11983t = view;
        this.f11982s = activity;
    }
}
