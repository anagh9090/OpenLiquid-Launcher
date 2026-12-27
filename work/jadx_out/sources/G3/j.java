package G3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new A1.j(7);

    /* renamed from: A, reason: collision with root package name */
    public int f1336A;

    /* renamed from: B, reason: collision with root package name */
    public float f1337B;

    /* renamed from: C, reason: collision with root package name */
    public float f1338C;

    /* renamed from: D, reason: collision with root package name */
    public float f1339D;

    /* renamed from: E, reason: collision with root package name */
    public int f1340E;

    /* renamed from: F, reason: collision with root package name */
    public float f1341F;

    /* renamed from: G, reason: collision with root package name */
    public int f1342G;

    /* renamed from: H, reason: collision with root package name */
    public int f1343H;

    /* renamed from: I, reason: collision with root package name */
    public int f1344I;

    /* renamed from: J, reason: collision with root package name */
    public int f1345J;

    /* renamed from: K, reason: collision with root package name */
    public int f1346K;

    /* renamed from: L, reason: collision with root package name */
    public int f1347L;

    /* renamed from: M, reason: collision with root package name */
    public int f1348M;

    /* renamed from: N, reason: collision with root package name */
    public int f1349N;

    /* renamed from: O, reason: collision with root package name */
    public CharSequence f1350O;

    /* renamed from: P, reason: collision with root package name */
    public int f1351P;

    /* renamed from: Q, reason: collision with root package name */
    public Uri f1352Q;

    /* renamed from: R, reason: collision with root package name */
    public Bitmap.CompressFormat f1353R;

    /* renamed from: S, reason: collision with root package name */
    public int f1354S;

    /* renamed from: T, reason: collision with root package name */
    public int f1355T;

    /* renamed from: U, reason: collision with root package name */
    public int f1356U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f1357V;

    /* renamed from: W, reason: collision with root package name */
    public Rect f1358W;

    /* renamed from: X, reason: collision with root package name */
    public int f1359X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1360Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f1361Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f1362a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f1363b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f1364c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f1365d0;

    /* renamed from: e0, reason: collision with root package name */
    public CharSequence f1366e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f1367g0;

    /* renamed from: k, reason: collision with root package name */
    public k f1368k;

    /* renamed from: l, reason: collision with root package name */
    public float f1369l;

    /* renamed from: m, reason: collision with root package name */
    public float f1370m;

    /* renamed from: n, reason: collision with root package name */
    public float f1371n;

    /* renamed from: o, reason: collision with root package name */
    public l f1372o;

    /* renamed from: p, reason: collision with root package name */
    public r f1373p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1374q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1375r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1376s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1377t;

    /* renamed from: u, reason: collision with root package name */
    public int f1378u;

    /* renamed from: v, reason: collision with root package name */
    public float f1379v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f1380w;

    /* renamed from: x, reason: collision with root package name */
    public int f1381x;

    /* renamed from: y, reason: collision with root package name */
    public int f1382y;

    /* renamed from: z, reason: collision with root package name */
    public float f1383z;

    public j() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        this.f1368k = k.f1384k;
        this.f1369l = 0.23f;
        this.f1370m = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        this.f1371n = TypedValue.applyDimension(1, 24.0f, displayMetrics);
        this.f1372o = l.f1387k;
        this.f1373p = r.f1390k;
        this.f1374q = true;
        this.f1375r = true;
        this.f1376s = true;
        this.f1377t = false;
        this.f1378u = 4;
        this.f1379v = 0.1f;
        this.f1380w = false;
        this.f1381x = 1;
        this.f1382y = 1;
        this.f1383z = TypedValue.applyDimension(1, 2.0f, displayMetrics);
        this.f1336A = Color.argb(170, 255, 255, 255);
        this.f1337B = TypedValue.applyDimension(1, 2.0f, displayMetrics);
        this.f1338C = TypedValue.applyDimension(1, 5.0f, displayMetrics);
        this.f1339D = TypedValue.applyDimension(1, 14.0f, displayMetrics);
        this.f1340E = -1;
        this.f1341F = TypedValue.applyDimension(1, 1.0f, displayMetrics);
        this.f1342G = Color.argb(170, 255, 255, 255);
        this.f1343H = Color.argb(119, 0, 0, 0);
        this.f1344I = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.f1345J = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.f1346K = 40;
        this.f1347L = 40;
        this.f1348M = 99999;
        this.f1349N = 99999;
        this.f1350O = "";
        this.f1351P = 0;
        this.f1352Q = Uri.EMPTY;
        this.f1353R = Bitmap.CompressFormat.JPEG;
        this.f1354S = 90;
        this.f1355T = 0;
        this.f1356U = 0;
        this.f1367g0 = 1;
        this.f1357V = false;
        this.f1358W = null;
        this.f1359X = -1;
        this.f1360Y = true;
        this.f1361Z = true;
        this.f1362a0 = false;
        this.f1363b0 = 90;
        this.f1364c0 = false;
        this.f1365d0 = false;
        this.f1366e0 = null;
        this.f0 = 0;
    }

    public final void b() {
        if (this.f1378u >= 0) {
            if (this.f1371n >= 0.0f) {
                float f6 = this.f1379v;
                if (f6 >= 0.0f && f6 < 0.5d) {
                    if (this.f1381x > 0) {
                        if (this.f1382y > 0) {
                            if (this.f1383z >= 0.0f) {
                                if (this.f1337B >= 0.0f) {
                                    if (this.f1341F >= 0.0f) {
                                        if (this.f1345J >= 0) {
                                            int i6 = this.f1346K;
                                            if (i6 >= 0) {
                                                int i7 = this.f1347L;
                                                if (i7 >= 0) {
                                                    if (this.f1348M >= i6) {
                                                        if (this.f1349N >= i7) {
                                                            if (this.f1355T >= 0) {
                                                                if (this.f1356U >= 0) {
                                                                    int i8 = this.f1363b0;
                                                                    if (i8 >= 0 && i8 <= 360) {
                                                                        return;
                                                                    } else {
                                                                        throw new IllegalArgumentException("Cannot set rotation degrees value to a number < 0 or > 360");
                                                                    }
                                                                }
                                                                throw new IllegalArgumentException("Cannot set request height value to a number < 0 ");
                                                            }
                                                            throw new IllegalArgumentException("Cannot set request width value to a number < 0 ");
                                                        }
                                                        throw new IllegalArgumentException("Cannot set max crop result height to smaller value than min crop result height");
                                                    }
                                                    throw new IllegalArgumentException("Cannot set max crop result width to smaller value than min crop result width");
                                                }
                                                throw new IllegalArgumentException("Cannot set min crop result height value to a number < 0 ");
                                            }
                                            throw new IllegalArgumentException("Cannot set min crop result width value to a number < 0 ");
                                        }
                                        throw new IllegalArgumentException("Cannot set min crop window height value to a number < 0 ");
                                    }
                                    throw new IllegalArgumentException("Cannot set guidelines thickness value to a number less than 0.");
                                }
                                throw new IllegalArgumentException("Cannot set corner thickness value to a number less than 0.");
                            }
                            throw new IllegalArgumentException("Cannot set line thickness value to a number less than 0.");
                        }
                        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
                    }
                    throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
                }
                throw new IllegalArgumentException("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
            }
            throw new IllegalArgumentException("Cannot set touch radius value to a number <= 0 ");
        }
        throw new IllegalArgumentException("Cannot set max zoom to a number < 1");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1368k.ordinal());
        parcel.writeFloat(this.f1369l);
        parcel.writeFloat(this.f1370m);
        parcel.writeFloat(this.f1371n);
        parcel.writeInt(this.f1372o.ordinal());
        parcel.writeInt(this.f1373p.ordinal());
        parcel.writeByte(this.f1374q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1375r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1376s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1377t ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f1378u);
        parcel.writeFloat(this.f1379v);
        parcel.writeByte(this.f1380w ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f1381x);
        parcel.writeInt(this.f1382y);
        parcel.writeFloat(this.f1383z);
        parcel.writeInt(this.f1336A);
        parcel.writeFloat(this.f1337B);
        parcel.writeFloat(this.f1338C);
        parcel.writeFloat(this.f1339D);
        parcel.writeInt(this.f1340E);
        parcel.writeFloat(this.f1341F);
        parcel.writeInt(this.f1342G);
        parcel.writeInt(this.f1343H);
        parcel.writeInt(this.f1344I);
        parcel.writeInt(this.f1345J);
        parcel.writeInt(this.f1346K);
        parcel.writeInt(this.f1347L);
        parcel.writeInt(this.f1348M);
        parcel.writeInt(this.f1349N);
        TextUtils.writeToParcel(this.f1350O, parcel, i6);
        parcel.writeInt(this.f1351P);
        parcel.writeParcelable(this.f1352Q, i6);
        parcel.writeString(this.f1353R.name());
        parcel.writeInt(this.f1354S);
        parcel.writeInt(this.f1355T);
        parcel.writeInt(this.f1356U);
        parcel.writeInt(u.f.a(this.f1367g0));
        parcel.writeInt(this.f1357V ? 1 : 0);
        parcel.writeParcelable(this.f1358W, i6);
        parcel.writeInt(this.f1359X);
        parcel.writeByte(this.f1360Y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1361Z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1362a0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f1363b0);
        parcel.writeByte(this.f1364c0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1365d0 ? (byte) 1 : (byte) 0);
        TextUtils.writeToParcel(this.f1366e0, parcel, i6);
        parcel.writeInt(this.f0);
    }
}
