package s3;

import android.graphics.Rect;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.f3;
import java.util.Comparator;
import java.util.HashMap;

/* renamed from: s3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2113b implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24033k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f24034l;

    public /* synthetic */ C2113b(int i6, Object obj) {
        this.f24033k = i6;
        this.f24034l = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long longValue;
        Object obj3 = this.f24034l;
        switch (this.f24033k) {
            case 0:
                return ((g2.e) obj3).m((String) obj, (String) obj2);
            case 1:
                C0846k c0846k = (C0846k) obj3;
                Long l2 = (Long) ((HashMap) c0846k.f12734j).get((W2) obj);
                Long l5 = (Long) ((HashMap) c0846k.f12734j).get((W2) obj2);
                long j6 = 0;
                if (l2 == null) {
                    longValue = 0;
                } else {
                    longValue = l2.longValue();
                }
                if (l5 != null) {
                    j6 = l5.longValue();
                }
                Rect rect = f3.f18250a;
                if (longValue < j6) {
                    return -1;
                }
                if (longValue == j6) {
                    return 0;
                }
                return 1;
            default:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int compareTo = Boolean.valueOf(materialButton.f16119x).compareTo(Boolean.valueOf(materialButton2.f16119x));
                if (compareTo == 0) {
                    int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                    if (compareTo2 == 0) {
                        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                        return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
                    }
                    return compareTo2;
                }
                return compareTo;
        }
    }
}
