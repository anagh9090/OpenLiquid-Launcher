package p3;

import android.content.Context;
import android.content.Intent;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1553a2;
import java.util.ArrayList;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

/* renamed from: p3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2009d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23445k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f23446l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f23447m;

    public /* synthetic */ RunnableC2009d(int i6, Object obj, Object obj2) {
        this.f23445k = i6;
        this.f23446l = obj;
        this.f23447m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23445k) {
            case 0:
                ((C2012g) this.f23446l).w((ArrayList) this.f23447m);
                return;
            case 1:
                ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f23446l).s0((BubbleTextView) this.f23447m);
                return;
            case 2:
                ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f23446l).t0((C1553a2) this.f23447m);
                return;
            default:
                Context context = (Context) this.f23446l;
                Intent intent = (Intent) this.f23447m;
                try {
                    e5.b.x(context).edit().commit();
                } catch (Throwable unused) {
                }
                try {
                    context.sendBroadcast(intent);
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
        }
    }
}
