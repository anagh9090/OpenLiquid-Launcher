package h0;

import B.j;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.PriorityQueue;

/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1781b {

    /* renamed from: f, reason: collision with root package name */
    public static final j f21596f = new j(8);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f21597a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f21598b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21599c;

    /* renamed from: d, reason: collision with root package name */
    public final C1782c[] f21600d;
    public final float[] e = new float[3];

    public C1781b(int[] iArr, int i6, C1782c[] c1782cArr) {
        C1780a c1780a;
        int i7;
        int i8 = 1;
        this.f21600d = c1782cArr;
        int[] iArr2 = new int[32768];
        this.f21598b = iArr2;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            int b2 = b(Color.blue(i10), 8, 5) | (b(Color.red(i10), 8, 5) << 10) | (b(Color.green(i10), 8, 5) << 5);
            iArr[i9] = b2;
            iArr2[b2] = iArr2[b2] + 1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 32768; i12++) {
            if (iArr2[i12] > 0) {
                int rgb = Color.rgb(b((i12 >> 10) & 31, 5, 8), b((i12 >> 5) & 31, 5, 8), b(i12 & 31, 5, 8));
                ThreadLocal threadLocal = H.a.f1410a;
                int red = Color.red(rgb);
                int green = Color.green(rgb);
                int blue = Color.blue(rgb);
                float[] fArr = this.e;
                H.a.a(red, green, blue, fArr);
                if (c(fArr)) {
                    iArr2[i12] = 0;
                }
            }
            if (iArr2[i12] > 0) {
                i11++;
            }
        }
        int[] iArr3 = new int[i11];
        this.f21597a = iArr3;
        int i13 = 0;
        for (int i14 = 0; i14 < 32768; i14++) {
            if (iArr2[i14] > 0) {
                iArr3[i13] = i14;
                i13++;
            }
        }
        if (i11 <= i6) {
            this.f21599c = new ArrayList();
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = iArr3[i15];
                this.f21599c.add(new d(Color.rgb(b((i16 >> 10) & 31, 5, 8), b((i16 >> 5) & 31, 5, 8), b(i16 & 31, 5, 8)), iArr2[i16]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i6, f21596f);
        priorityQueue.offer(new C1780a(this, 0, this.f21597a.length - 1));
        while (priorityQueue.size() < i6 && (c1780a = (C1780a) priorityQueue.poll()) != null) {
            int i17 = c1780a.f21589b;
            int i18 = c1780a.f21588a;
            if ((i17 + 1) - i18 <= i8) {
                break;
            }
            if ((i17 + 1) - i18 > i8) {
                int i19 = c1780a.e - c1780a.f21591d;
                int i20 = c1780a.g - c1780a.f21592f;
                int i21 = c1780a.f21594i - c1780a.f21593h;
                if (i19 >= i20 && i19 >= i21) {
                    i7 = -3;
                } else if (i20 >= i19 && i20 >= i21) {
                    i7 = -2;
                } else {
                    i7 = -1;
                }
                C1781b c1781b = c1780a.f21595j;
                int[] iArr4 = c1781b.f21597a;
                a(iArr4, i7, i18, i17);
                Arrays.sort(iArr4, i18, c1780a.f21589b + i8);
                a(iArr4, i7, i18, c1780a.f21589b);
                int i22 = c1780a.f21590c / 2;
                int i23 = i18;
                int i24 = 0;
                while (true) {
                    int i25 = c1780a.f21589b;
                    if (i23 <= i25) {
                        i24 += c1781b.f21598b[iArr4[i23]];
                        if (i24 >= i22) {
                            i18 = Math.min(i25 - 1, i23);
                            break;
                        }
                        i23++;
                    }
                }
                C1780a c1780a2 = new C1780a(c1781b, i18 + 1, c1780a.f21589b);
                c1780a.f21589b = i18;
                c1780a.a();
                priorityQueue.offer(c1780a2);
                priorityQueue.offer(c1780a);
                i8 = 1;
            } else {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            C1780a c1780a3 = (C1780a) it.next();
            C1781b c1781b2 = c1780a3.f21595j;
            int[] iArr5 = c1781b2.f21597a;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            for (int i30 = c1780a3.f21588a; i30 <= c1780a3.f21589b; i30++) {
                int i31 = iArr5[i30];
                int i32 = c1781b2.f21598b[i31];
                i27 += i32;
                i26 = (((i31 >> 10) & 31) * i32) + i26;
                i28 = (((i31 >> 5) & 31) * i32) + i28;
                i29 += i32 * (i31 & 31);
            }
            float f6 = i27;
            d dVar = new d(Color.rgb(b(Math.round(i26 / f6), 5, 8), b(Math.round(i28 / f6), 5, 8), b(Math.round(i29 / f6), 5, 8)), i27);
            if (!c(dVar.b())) {
                arrayList.add(dVar);
            }
        }
        this.f21599c = arrayList;
    }

    public static void a(int[] iArr, int i6, int i7, int i8) {
        if (i6 != -2) {
            if (i6 == -1) {
                while (i7 <= i8) {
                    int i9 = iArr[i7];
                    iArr[i7] = ((i9 >> 10) & 31) | ((i9 & 31) << 10) | (((i9 >> 5) & 31) << 5);
                    i7++;
                }
                return;
            }
            return;
        }
        while (i7 <= i8) {
            int i10 = iArr[i7];
            iArr[i7] = (i10 & 31) | (((i10 >> 5) & 31) << 10) | (((i10 >> 10) & 31) << 5);
            i7++;
        }
    }

    public static int b(int i6, int i7, int i8) {
        int i9;
        if (i8 > i7) {
            i9 = i6 << (i8 - i7);
        } else {
            i9 = i6 >> (i7 - i8);
        }
        return i9 & ((1 << i8) - 1);
    }

    public final boolean c(float[] fArr) {
        C1782c[] c1782cArr = this.f21600d;
        if (c1782cArr != null && c1782cArr.length > 0) {
            for (C1782c c1782c : c1782cArr) {
                c1782c.getClass();
                float f6 = fArr[2];
                if (f6 < 0.95f && f6 > 0.05f) {
                    float f7 = fArr[0];
                    if (f7 < 10.0f || f7 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
