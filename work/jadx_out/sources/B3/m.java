package B3;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.weather.WeatherFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import s3.C2117f;
import s3.C2119h;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f576k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f577l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f578m;

    public /* synthetic */ m(int i6, Object obj, Object obj2) {
        this.f576k = i6;
        this.f577l = obj;
        this.f578m = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0135 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:50:0x00b6, B:54:0x00be, B:55:0x00c8, B:57:0x00ce, B:58:0x00dd, B:60:0x00eb, B:64:0x00f8, B:66:0x0102, B:68:0x0106, B:70:0x0114, B:74:0x0121, B:76:0x012b, B:78:0x0135), top: B:49:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        String str;
        C2117f c2117f;
        CharSequence charSequence;
        C2119h c2119h;
        ArrayList arrayList;
        ArrayList arrayList2;
        C2117f c2117f2;
        ComponentName componentName;
        Drawable drawable;
        C1558c c1558c = null;
        Object obj = this.f578m;
        Object obj2 = this.f577l;
        switch (this.f576k) {
            case 0:
                int i6 = WidgetsContainerView.f19404u0;
                WidgetsContainerView widgetsContainerView = (WidgetsContainerView) obj2;
                ArrayList arrayList3 = new ArrayList();
                HashMap hashMap = new HashMap();
                try {
                    if (widgetsContainerView.f19413h0 != null) {
                        CharSequence charSequence2 = (CharSequence) obj;
                        if (charSequence2 != null) {
                            str = charSequence2.toString();
                        } else {
                            str = "";
                        }
                        if (str.isEmpty()) {
                            arrayList3.addAll(widgetsContainerView.f19413h0.f24064a);
                            hashMap.putAll(widgetsContainerView.f19413h0.f24066c);
                        } else {
                            String lowerCase = str.toLowerCase();
                            int size = widgetsContainerView.f19413h0.f24064a.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                ArrayList arrayList4 = widgetsContainerView.f19413h0.f24064a;
                                if (i7 < arrayList4.size() && i7 >= 0) {
                                    c2117f = (C2117f) arrayList4.get(i7);
                                    if (c2117f != null && (charSequence = c2117f.f18371y) != null && charSequence.toString().toLowerCase().contains(lowerCase)) {
                                        c2119h = widgetsContainerView.f19413h0;
                                        arrayList = c2119h.f24064a;
                                        if (i7 < arrayList.size() && i7 >= 0 && (c2117f2 = (C2117f) arrayList.get(i7)) != null) {
                                            arrayList2 = (ArrayList) c2119h.f24066c.get(c2117f2);
                                            if (arrayList2 == null) {
                                                arrayList3.add(c2117f);
                                                hashMap.put(c2117f, arrayList2);
                                            }
                                        }
                                        arrayList2 = null;
                                        if (arrayList2 == null) {
                                        }
                                    }
                                }
                                c2117f = null;
                                if (c2117f != null) {
                                    c2119h = widgetsContainerView.f19413h0;
                                    arrayList = c2119h.f24064a;
                                    if (i7 < arrayList.size()) {
                                        arrayList2 = (ArrayList) c2119h.f24066c.get(c2117f2);
                                        if (arrayList2 == null) {
                                        }
                                    }
                                    arrayList2 = null;
                                    if (arrayList2 == null) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                return new u(arrayList3, hashMap);
            case 1:
                ArrayList arrayList5 = ((SearchViewLayout) obj2).f20369y;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    C1558c c1558c2 = (C1558c) obj3;
                    if (c1558c2 != null && (componentName = c1558c2.f17842E) != null && componentName.flattenToString().equals((String) obj)) {
                        c1558c = c1558c2;
                    }
                }
                if (c1558c != null) {
                    arrayList5.remove(c1558c);
                    arrayList5.add(0, c1558c);
                }
                return arrayList5;
            case 2:
                return com.luutinhit.launcher6.appslibrary.n.D((com.luutinhit.launcher6.appslibrary.n) obj2, (ArrayList) obj);
            case 3:
                int i9 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = (IconChangeActivity) obj2;
                iconChangeActivity.getClass();
                ComponentName unflattenFromString = ComponentName.unflattenFromString((String) obj);
                if (unflattenFromString != null) {
                    String packageName = unflattenFromString.getPackageName();
                    try {
                        drawable = iconChangeActivity.getPackageManager().getApplicationIcon(packageName);
                        if (drawable == null) {
                            drawable = iconChangeActivity.getPackageManager().getApplicationInfo(packageName, 128).loadIcon(iconChangeActivity.getPackageManager());
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    if (drawable != null) {
                        return null;
                    }
                    return f3.j(drawable, com.luutinhit.launcher6.compat.q.b(), iconChangeActivity.f19778K);
                }
                drawable = null;
                if (drawable != null) {
                }
            case 4:
                return WeatherFragment.a0((com.luutinhit.weather.network.m) obj2, (String) obj);
            case 5:
                J4.b bVar = WeatherFragment.f20814Y0;
                return WeatherFragment.a0(com.luutinhit.weather.network.n.x((Context) obj2), (String) obj);
            default:
                return WeatherFragment.Z((String) obj, (List) obj2);
        }
    }
}
