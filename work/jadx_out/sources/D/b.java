package D;

import android.app.Activity;
import android.app.Notification;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import p.BinderC1995c;
import r0.AbstractC2054I;
import r0.C2081p;
import r0.C2084s;
import r0.e0;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f761k;

    /* renamed from: l, reason: collision with root package name */
    public final int f762l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f763m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f764n;

    public /* synthetic */ b(Object obj, int i6, Object obj2, int i7) {
        this.f761k = i7;
        this.f764n = obj;
        this.f762l = i6;
        this.f763m = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f761k) {
            case 0:
                String[] strArr = (String[]) this.f763m;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) this.f764n;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    iArr[i6] = packageManager.checkPermission(strArr[i6], packageName);
                }
                ((d) activity).onRequestPermissionsResult(this.f762l, strArr, iArr);
                return;
            case 1:
                ((SystemForegroundService) this.f764n).f6665o.notify(this.f762l, (Notification) this.f763m);
                return;
            case 2:
                Object obj = ((androidx.media.j) this.f763m).f6352l;
                androidx.activity.d dVar = (androidx.activity.d) this.f764n;
                String str = (String) dVar.f4826b.get(Integer.valueOf(this.f762l));
                if (str != null) {
                    androidx.activity.result.d dVar2 = (androidx.activity.result.d) dVar.f4829f.get(str);
                    if (dVar2 != null) {
                        androidx.activity.result.b bVar = dVar2.f4821a;
                        if (dVar.e.remove(str)) {
                            bVar.m(obj);
                            return;
                        }
                        return;
                    }
                    dVar.f4830h.remove(str);
                    dVar.g.put(str, obj);
                    return;
                }
                return;
            case 3:
                ((androidx.activity.d) this.f764n).a(this.f762l, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f763m));
                return;
            case 4:
                Intent intent = (Intent) this.f764n;
                ((androidx.work.impl.background.systemalarm.g) this.f763m).b(this.f762l, intent);
                return;
            case 5:
                ((TextView) this.f763m).setTypeface((Typeface) this.f764n, this.f762l);
                return;
            case 6:
                ((BinderC1995c) this.f764n).f23382l.d(this.f762l, (Bundle) this.f763m);
                return;
            case 7:
                C2084s c2084s = (C2084s) this.f764n;
                RecyclerView recyclerView = c2084s.f23815B;
                if (recyclerView != null && recyclerView.f6405C) {
                    C2081p c2081p = (C2081p) this.f763m;
                    if (!c2081p.f23803u) {
                        e0 e0Var = c2081p.f23797o;
                        if (e0Var.f() != -1) {
                            AbstractC2054I itemAnimator = c2084s.f23815B.getItemAnimator();
                            if (itemAnimator == null || !itemAnimator.f()) {
                                ArrayList arrayList = c2084s.f23841z;
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    if (((C2081p) arrayList.get(i7)).f23804v) {
                                    }
                                }
                                c2084s.f23838w.p(e0Var, this.f762l);
                                return;
                            }
                            c2084s.f23815B.post(this);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((BottomSheetBehavior) this.f764n).D(this.f762l, (View) this.f763m, false);
                return;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, int i6, int i7) {
        this.f761k = i7;
        this.f763m = obj;
        this.f764n = obj2;
        this.f762l = i6;
    }

    public /* synthetic */ b(Object obj, Object obj2, int i6, int i7, boolean z5) {
        this.f761k = i7;
        this.f764n = obj;
        this.f763m = obj2;
        this.f762l = i6;
    }
}
