package androidx.emoji2.text;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import h0.C1781b;
import h0.C1782c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import r.C2039e;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public int f5976a;

    /* renamed from: b, reason: collision with root package name */
    public int f5977b;

    /* renamed from: c, reason: collision with root package name */
    public int f5978c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5979d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5980f;

    public m(p pVar) {
        this.f5976a = 1;
        this.f5979d = pVar;
        this.e = pVar;
    }

    public int a(int i6) {
        p pVar;
        SparseArray sparseArray = ((p) this.e).f5990a;
        if (sparseArray == null) {
            pVar = null;
        } else {
            pVar = (p) sparseArray.get(i6);
        }
        int i7 = 1;
        if (this.f5976a != 2) {
            if (pVar == null) {
                c();
            } else {
                this.f5976a = 2;
                this.e = pVar;
                this.f5978c = 1;
                i7 = 2;
            }
        } else {
            if (pVar != null) {
                this.e = pVar;
                this.f5978c++;
            } else if (i6 == 65038) {
                c();
            } else if (i6 != 65039) {
                p pVar2 = (p) this.e;
                if (pVar2.f5991b != null) {
                    if (this.f5978c == 1) {
                        if (d()) {
                            this.f5980f = (p) this.e;
                            c();
                        } else {
                            c();
                        }
                    } else {
                        this.f5980f = pVar2;
                        c();
                    }
                    i7 = 3;
                } else {
                    c();
                }
            }
            i7 = 2;
        }
        this.f5977b = i6;
        return i7;
    }

    public h0.e b() {
        int max;
        Bitmap createScaledBitmap;
        C1782c[] c1782cArr;
        int i6;
        int i7;
        float f6;
        float f7;
        float f8;
        Bitmap bitmap = (Bitmap) this.f5979d;
        if (bitmap != null) {
            int i8 = this.f5977b;
            double d6 = -1.0d;
            if (i8 > 0) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                if (height > i8) {
                    d6 = Math.sqrt(i8 / height);
                }
            } else {
                int i9 = this.f5978c;
                if (i9 > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i9) {
                    d6 = i9 / max;
                }
            }
            if (d6 <= 0.0d) {
                createScaledBitmap = bitmap;
            } else {
                createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d6), (int) Math.ceil(bitmap.getHeight() * d6), false);
            }
            int width = createScaledBitmap.getWidth();
            int height2 = createScaledBitmap.getHeight();
            int[] iArr = new int[width * height2];
            createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
            int i10 = this.f5976a;
            ArrayList arrayList = (ArrayList) this.f5980f;
            if (arrayList.isEmpty()) {
                c1782cArr = null;
            } else {
                c1782cArr = (C1782c[]) arrayList.toArray(new C1782c[arrayList.size()]);
            }
            C1781b c1781b = new C1781b(iArr, i10, c1782cArr);
            if (createScaledBitmap != bitmap) {
                createScaledBitmap.recycle();
            }
            ArrayList arrayList2 = c1781b.f21599c;
            ArrayList arrayList3 = (ArrayList) this.e;
            h0.e eVar = new h0.e(arrayList2, arrayList3);
            int size = arrayList3.size();
            int i11 = 0;
            while (true) {
                SparseBooleanArray sparseBooleanArray = eVar.f21610c;
                if (i11 < size) {
                    h0.f fVar = (h0.f) arrayList3.get(i11);
                    float[] fArr = fVar.f21618c;
                    float f9 = 0.0f;
                    for (float f10 : fArr) {
                        if (f10 > 0.0f) {
                            f9 += f10;
                        }
                    }
                    if (f9 != 0.0f) {
                        int length = fArr.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            float f11 = fArr[i12];
                            if (f11 > 0.0f) {
                                fArr[i12] = f11 / f9;
                            }
                        }
                    }
                    C2039e c2039e = eVar.f21609b;
                    ArrayList arrayList4 = eVar.f21608a;
                    int size2 = arrayList4.size();
                    int i13 = 0;
                    h0.d dVar = null;
                    float f12 = 0.0f;
                    while (i13 < size2) {
                        h0.d dVar2 = (h0.d) arrayList4.get(i13);
                        float[] b2 = dVar2.b();
                        float f13 = b2[1];
                        float[] fArr2 = fVar.f21616a;
                        if (f13 >= fArr2[0] && f13 <= fArr2[2]) {
                            float f14 = b2[2];
                            float[] fArr3 = fVar.f21617b;
                            if (f14 >= fArr3[0] && f14 <= fArr3[2] && !sparseBooleanArray.get(dVar2.f21604d)) {
                                float[] b6 = dVar2.b();
                                h0.d dVar3 = eVar.f21611d;
                                if (dVar3 != null) {
                                    i7 = dVar3.e;
                                } else {
                                    i7 = 1;
                                }
                                i6 = size;
                                float[] fArr4 = fVar.f21618c;
                                float f15 = fArr4[0];
                                if (f15 > 0.0f) {
                                    f6 = (1.0f - Math.abs(b6[1] - fArr2[1])) * f15;
                                } else {
                                    f6 = 0.0f;
                                }
                                float f16 = fArr4[1];
                                if (f16 > 0.0f) {
                                    f7 = (1.0f - Math.abs(b6[2] - fArr3[1])) * f16;
                                } else {
                                    f7 = 0.0f;
                                }
                                float f17 = fArr4[2];
                                if (f17 > 0.0f) {
                                    f8 = (dVar2.e / i7) * f17;
                                } else {
                                    f8 = 0.0f;
                                }
                                float f18 = f6 + f7 + f8;
                                if (dVar == null || f18 > f12) {
                                    dVar = dVar2;
                                    f12 = f18;
                                }
                                i13++;
                                size = i6;
                            }
                        }
                        i6 = size;
                        i13++;
                        size = i6;
                    }
                    int i14 = size;
                    if (dVar != null) {
                        sparseBooleanArray.append(dVar.f21604d, true);
                    }
                    c2039e.put(fVar, dVar);
                    i11++;
                    size = i14;
                } else {
                    sparseBooleanArray.clear();
                    return eVar;
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    public void c() {
        this.f5976a = 1;
        this.e = (p) this.f5979d;
        this.f5978c = 0;
    }

    public boolean d() {
        Y.a b2 = ((p) this.e).f5991b.b();
        int a6 = b2.a(6);
        if ((a6 != 0 && ((ByteBuffer) b2.f2205n).get(a6 + b2.f2202k) != 0) || this.f5977b == 65039) {
            return true;
        }
        return false;
    }

    public m(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f5976a = 16;
        this.f5977b = 12544;
        this.f5978c = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f5980f = arrayList2;
        if (bitmap != null && !bitmap.isRecycled()) {
            arrayList2.add(h0.e.e);
            this.f5979d = bitmap;
            arrayList.add(h0.f.f21612d);
            arrayList.add(h0.f.e);
            arrayList.add(h0.f.f21613f);
            arrayList.add(h0.f.g);
            arrayList.add(h0.f.f21614h);
            arrayList.add(h0.f.f21615i);
            return;
        }
        throw new IllegalArgumentException("Bitmap is not valid");
    }
}
