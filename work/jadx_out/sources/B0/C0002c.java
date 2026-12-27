package B0;

import O.S;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import java.util.WeakHashMap;

/* renamed from: B0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0002c extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f219a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0002c(int i6, Class cls, String str) {
        super(cls, str);
        this.f219a = i6;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f219a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(w.f284a.a0((View) obj));
            case 6:
                WeakHashMap weakHashMap = S.f2213a;
                return ((View) obj).getClipBounds();
            default:
                return Float.valueOf(((SwitchCompat) obj).f5215J);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f219a) {
            case 0:
                f fVar = (f) obj;
                PointF pointF = (PointF) obj2;
                fVar.getClass();
                fVar.f222a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                fVar.f223b = round;
                int i6 = fVar.f226f + 1;
                fVar.f226f = i6;
                if (i6 == fVar.g) {
                    w.a(fVar.e, fVar.f222a, round, fVar.f224c, fVar.f225d);
                    fVar.f226f = 0;
                    fVar.g = 0;
                    return;
                }
                return;
            case 1:
                f fVar2 = (f) obj;
                PointF pointF2 = (PointF) obj2;
                fVar2.getClass();
                fVar2.f224c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                fVar2.f225d = round2;
                int i7 = fVar2.g + 1;
                fVar2.g = i7;
                if (fVar2.f226f == i7) {
                    w.a(fVar2.e, fVar2.f222a, fVar2.f223b, fVar2.f224c, round2);
                    fVar2.f226f = 0;
                    fVar2.g = 0;
                    return;
                }
                return;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                w.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                return;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                w.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                return;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                w.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                return;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                w.f284a.b0((View) obj, floatValue);
                return;
            case 6:
                WeakHashMap weakHashMap = S.f2213a;
                ((View) obj).setClipBounds((Rect) obj2);
                return;
            default:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                return;
        }
    }
}
