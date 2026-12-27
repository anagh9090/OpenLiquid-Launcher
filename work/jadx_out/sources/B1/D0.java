package B1;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.F9;
import com.google.android.gms.internal.ads.J9;
import com.google.android.gms.internal.ads.Ll;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class D0 extends AbstractBinderC1423x5 implements J9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f306k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f307l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(int i6, Object obj) {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
        this.f306k = i6;
        this.f307l = obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            ArrayList createTypedArrayList = parcel.createTypedArrayList(F9.CREATOR);
            AbstractC1467y5.b(parcel);
            I1(createTypedArrayList);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.J9
    public final void I1(List list) {
        int i6;
        ArrayList arrayList;
        switch (this.f306k) {
            case 0:
                synchronized (((E0) this.f307l).f309a) {
                    E0 e02 = (E0) this.f307l;
                    e02.f310b = false;
                    e02.f311c = true;
                    arrayList = new ArrayList((ArrayList) ((E0) this.f307l).e);
                    ((ArrayList) ((E0) this.f307l).e).clear();
                }
                E0.o(list);
                int size = arrayList.size();
                for (i6 = 0; i6 < size; i6++) {
                    ((H3.d) arrayList.get(i6)).a();
                }
                return;
            default:
                ((Ll) this.f307l).b(list);
                return;
        }
    }
}
