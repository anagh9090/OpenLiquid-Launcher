package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import w4.AbstractC2213j;

/* loaded from: classes.dex */
public final class x extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6233i;

    public /* synthetic */ x(int i6) {
        this.f6233i = i6;
    }

    @Override // e2.e
    public final Object H(int i6, Intent intent) {
        boolean z5;
        switch (this.f6233i) {
            case 0:
                return new androidx.activity.result.a(i6, intent);
            case 1:
                w4.q qVar = w4.q.f24946k;
                if (i6 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i7 : intArrayExtra) {
                            if (i7 == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            arrayList.add(Boolean.valueOf(z5));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArrayExtra) {
                            if (str != null) {
                                arrayList2.add(str);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList3 = new ArrayList(Math.min(AbstractC2213j.q0(arrayList2), AbstractC2213j.q0(arrayList)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList3.add(new v4.b(it.next(), it2.next()));
                        }
                        return w4.s.p0(arrayList3);
                    }
                    return qVar;
                }
                return qVar;
            default:
                return new androidx.activity.result.a(i6, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e2.e
    public final Intent l(Context context, Intent intent) {
        Bundle bundleExtra;
        switch (this.f6233i) {
            case 0:
                androidx.activity.result.g gVar = (androidx.activity.result.g) intent;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent3 = gVar.f4832l;
                if (intent3 != null && (bundleExtra = intent3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent3.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        gVar = new androidx.activity.result.g(gVar.f4831k, gVar.f4833m, gVar.f4834n);
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
                if (B.A(2)) {
                    intent2.toString();
                }
                return intent2;
            case 1:
                String[] strArr = (String[]) intent;
                I4.d.e(strArr, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                I4.d.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            default:
                I4.d.e(intent, "input");
                return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e2.e
    public androidx.media.j v(Context context, Intent intent) {
        switch (this.f6233i) {
            case 1:
                String[] strArr = (String[]) intent;
                I4.d.e(strArr, "input");
                if (strArr.length == 0) {
                    return new androidx.media.j(8, w4.q.f24946k);
                }
                for (String str : strArr) {
                    if (android.support.v4.media.session.i.f(context, str) != 0) {
                        return null;
                    }
                }
                int o02 = w4.s.o0(strArr.length);
                if (o02 < 16) {
                    o02 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(o02);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new androidx.media.j(8, linkedHashMap);
            default:
                return super.v(context, intent);
        }
    }
}
