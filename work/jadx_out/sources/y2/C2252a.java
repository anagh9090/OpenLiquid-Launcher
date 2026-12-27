package y2;

import B.h;
import U.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2252a extends b {
    public static final Parcelable.Creator<C2252a> CREATOR = new h(13);

    /* renamed from: m, reason: collision with root package name */
    public final int f25126m;

    /* renamed from: n, reason: collision with root package name */
    public final int f25127n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f25128o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f25129p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f25130q;

    public C2252a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f25126m = parcel.readInt();
        this.f25127n = parcel.readInt();
        this.f25128o = parcel.readInt() == 1;
        this.f25129p = parcel.readInt() == 1;
        this.f25130q = parcel.readInt() == 1;
    }

    @Override // U.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f25126m);
        parcel.writeInt(this.f25127n);
        parcel.writeInt(this.f25128o ? 1 : 0);
        parcel.writeInt(this.f25129p ? 1 : 0);
        parcel.writeInt(this.f25130q ? 1 : 0);
    }

    public C2252a(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f25126m = bottomSheetBehavior.f16065J;
        this.f25127n = bottomSheetBehavior.f16086d;
        this.f25128o = bottomSheetBehavior.f16084b;
        this.f25129p = bottomSheetBehavior.f16062G;
        this.f25130q = bottomSheetBehavior.f16063H;
    }
}
