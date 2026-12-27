package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.renderscript.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import v.C2162e;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f5812h = {0, 4, 8};

    /* renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f5813i;

    /* renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f5814j;

    /* renamed from: a, reason: collision with root package name */
    public String f5815a;

    /* renamed from: b, reason: collision with root package name */
    public String f5816b = "";

    /* renamed from: c, reason: collision with root package name */
    public String[] f5817c = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public int f5818d = 0;
    public final HashMap e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f5819f = true;
    public final HashMap g = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5813i = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f5814j = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static k d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        k kVar = new k();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, t.f5822c);
        q(kVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return kVar;
    }

    public static int[] h(Barrier barrier, String str) {
        int i6;
        Object designInformation;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i7 = 0;
        int i8 = 0;
        while (i7 < split.length) {
            String trim = split[i7].trim();
            try {
                i6 = s.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i6 = 0;
            }
            if (i6 == 0) {
                i6 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i6 == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i6 = ((Integer) designInformation).intValue();
            }
            iArr[i8] = i6;
            i7++;
            i8++;
        }
        if (i8 != split.length) {
            return Arrays.copyOf(iArr, i8);
        }
        return iArr;
    }

    public static k i(Context context, AttributeSet attributeSet, boolean z5) {
        int[] iArr;
        k kVar = new k();
        if (z5) {
            iArr = t.f5822c;
        } else {
            iArr = t.f5820a;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (z5) {
            q(kVar, obtainStyledAttributes);
        } else {
            int indexCount = obtainStyledAttributes.getIndexCount();
            int i6 = 0;
            while (true) {
                l lVar = kVar.e;
                if (i6 < indexCount) {
                    int index = obtainStyledAttributes.getIndex(i6);
                    n nVar = kVar.f5713c;
                    o oVar = kVar.f5715f;
                    m mVar = kVar.f5714d;
                    if (index != 1 && 23 != index && 24 != index) {
                        mVar.f5784a = true;
                        lVar.f5746b = true;
                        nVar.f5795a = true;
                        oVar.f5800a = true;
                    }
                    SparseIntArray sparseIntArray = f5813i;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            lVar.f5773q = n(obtainStyledAttributes, index, lVar.f5773q);
                            break;
                        case 2:
                            lVar.f5727J = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5727J);
                            break;
                        case 3:
                            lVar.f5771p = n(obtainStyledAttributes, index, lVar.f5771p);
                            break;
                        case 4:
                            lVar.f5769o = n(obtainStyledAttributes, index, lVar.f5769o);
                            break;
                        case 5:
                            lVar.f5782z = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            lVar.f5721D = obtainStyledAttributes.getDimensionPixelOffset(index, lVar.f5721D);
                            break;
                        case 7:
                            lVar.f5722E = obtainStyledAttributes.getDimensionPixelOffset(index, lVar.f5722E);
                            break;
                        case 8:
                            lVar.f5728K = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5728K);
                            break;
                        case 9:
                            lVar.f5779w = n(obtainStyledAttributes, index, lVar.f5779w);
                            break;
                        case 10:
                            lVar.f5778v = n(obtainStyledAttributes, index, lVar.f5778v);
                            break;
                        case 11:
                            lVar.f5734Q = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5734Q);
                            break;
                        case 12:
                            lVar.f5735R = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5735R);
                            break;
                        case 13:
                            lVar.f5731N = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5731N);
                            break;
                        case 14:
                            lVar.f5733P = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5733P);
                            break;
                        case 15:
                            lVar.f5736S = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5736S);
                            break;
                        case 16:
                            lVar.f5732O = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5732O);
                            break;
                        case 17:
                            lVar.e = obtainStyledAttributes.getDimensionPixelOffset(index, lVar.e);
                            break;
                        case 18:
                            lVar.f5753f = obtainStyledAttributes.getDimensionPixelOffset(index, lVar.f5753f);
                            break;
                        case 19:
                            lVar.g = obtainStyledAttributes.getFloat(index, lVar.g);
                            break;
                        case 20:
                            lVar.f5780x = obtainStyledAttributes.getFloat(index, lVar.f5780x);
                            break;
                        case C0898l7.zzm /* 21 */:
                            lVar.f5750d = obtainStyledAttributes.getLayoutDimension(index, lVar.f5750d);
                            break;
                        case 22:
                            int i7 = obtainStyledAttributes.getInt(index, nVar.f5796b);
                            nVar.f5796b = i7;
                            nVar.f5796b = f5812h[i7];
                            break;
                        case 23:
                            lVar.f5748c = obtainStyledAttributes.getLayoutDimension(index, lVar.f5748c);
                            break;
                        case 24:
                            lVar.f5724G = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5724G);
                            break;
                        case 25:
                            lVar.f5757i = n(obtainStyledAttributes, index, lVar.f5757i);
                            break;
                        case 26:
                            lVar.f5759j = n(obtainStyledAttributes, index, lVar.f5759j);
                            break;
                        case 27:
                            lVar.f5723F = obtainStyledAttributes.getInt(index, lVar.f5723F);
                            break;
                        case 28:
                            lVar.f5725H = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5725H);
                            break;
                        case 29:
                            lVar.f5761k = n(obtainStyledAttributes, index, lVar.f5761k);
                            break;
                        case 30:
                            lVar.f5763l = n(obtainStyledAttributes, index, lVar.f5763l);
                            break;
                        case 31:
                            lVar.f5729L = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5729L);
                            break;
                        case 32:
                            lVar.f5776t = n(obtainStyledAttributes, index, lVar.f5776t);
                            break;
                        case 33:
                            lVar.f5777u = n(obtainStyledAttributes, index, lVar.f5777u);
                            break;
                        case 34:
                            lVar.f5726I = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5726I);
                            break;
                        case 35:
                            lVar.f5767n = n(obtainStyledAttributes, index, lVar.f5767n);
                            break;
                        case 36:
                            lVar.f5765m = n(obtainStyledAttributes, index, lVar.f5765m);
                            break;
                        case 37:
                            lVar.f5781y = obtainStyledAttributes.getFloat(index, lVar.f5781y);
                            break;
                        case 38:
                            kVar.f5711a = obtainStyledAttributes.getResourceId(index, kVar.f5711a);
                            break;
                        case 39:
                            lVar.f5739V = obtainStyledAttributes.getFloat(index, lVar.f5739V);
                            break;
                        case 40:
                            lVar.f5738U = obtainStyledAttributes.getFloat(index, lVar.f5738U);
                            break;
                        case 41:
                            lVar.f5740W = obtainStyledAttributes.getInt(index, lVar.f5740W);
                            break;
                        case 42:
                            lVar.f5741X = obtainStyledAttributes.getInt(index, lVar.f5741X);
                            break;
                        case 43:
                            nVar.f5798d = obtainStyledAttributes.getFloat(index, nVar.f5798d);
                            break;
                        case 44:
                            oVar.f5810m = true;
                            oVar.f5811n = obtainStyledAttributes.getDimension(index, oVar.f5811n);
                            break;
                        case 45:
                            oVar.f5802c = obtainStyledAttributes.getFloat(index, oVar.f5802c);
                            break;
                        case 46:
                            oVar.f5803d = obtainStyledAttributes.getFloat(index, oVar.f5803d);
                            break;
                        case 47:
                            oVar.e = obtainStyledAttributes.getFloat(index, oVar.e);
                            break;
                        case 48:
                            oVar.f5804f = obtainStyledAttributes.getFloat(index, oVar.f5804f);
                            break;
                        case 49:
                            oVar.g = obtainStyledAttributes.getDimension(index, oVar.g);
                            break;
                        case 50:
                            oVar.f5805h = obtainStyledAttributes.getDimension(index, oVar.f5805h);
                            break;
                        case 51:
                            oVar.f5807j = obtainStyledAttributes.getDimension(index, oVar.f5807j);
                            break;
                        case 52:
                            oVar.f5808k = obtainStyledAttributes.getDimension(index, oVar.f5808k);
                            break;
                        case 53:
                            oVar.f5809l = obtainStyledAttributes.getDimension(index, oVar.f5809l);
                            break;
                        case 54:
                            lVar.f5742Y = obtainStyledAttributes.getInt(index, lVar.f5742Y);
                            break;
                        case 55:
                            lVar.f5743Z = obtainStyledAttributes.getInt(index, lVar.f5743Z);
                            break;
                        case 56:
                            lVar.f5745a0 = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5745a0);
                            break;
                        case 57:
                            lVar.f5747b0 = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5747b0);
                            break;
                        case 58:
                            lVar.f5749c0 = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5749c0);
                            break;
                        case 59:
                            lVar.f5751d0 = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5751d0);
                            break;
                        case 60:
                            oVar.f5801b = obtainStyledAttributes.getFloat(index, oVar.f5801b);
                            break;
                        case 61:
                            lVar.f5718A = n(obtainStyledAttributes, index, lVar.f5718A);
                            break;
                        case 62:
                            lVar.f5719B = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5719B);
                            break;
                        case 63:
                            lVar.f5720C = obtainStyledAttributes.getFloat(index, lVar.f5720C);
                            break;
                        case 64:
                            mVar.f5785b = n(obtainStyledAttributes, index, mVar.f5785b);
                            break;
                        case 65:
                            if (obtainStyledAttributes.peekValue(index).type == 3) {
                                mVar.f5787d = obtainStyledAttributes.getString(index);
                                break;
                            } else {
                                mVar.f5787d = C2162e.f24313c[obtainStyledAttributes.getInteger(index, 0)];
                                break;
                            }
                        case 66:
                            mVar.f5788f = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            mVar.f5789h = obtainStyledAttributes.getFloat(index, mVar.f5789h);
                            break;
                        case 68:
                            nVar.e = obtainStyledAttributes.getFloat(index, nVar.e);
                            break;
                        case 69:
                            lVar.f5752e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            lVar.f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            break;
                        case 72:
                            lVar.f5754g0 = obtainStyledAttributes.getInt(index, lVar.f5754g0);
                            break;
                        case 73:
                            lVar.f5756h0 = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5756h0);
                            break;
                        case 74:
                            lVar.f5762k0 = obtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            lVar.f5770o0 = obtainStyledAttributes.getBoolean(index, lVar.f5770o0);
                            break;
                        case 76:
                            mVar.e = obtainStyledAttributes.getInt(index, mVar.e);
                            break;
                        case 77:
                            lVar.f5764l0 = obtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            nVar.f5797c = obtainStyledAttributes.getInt(index, nVar.f5797c);
                            break;
                        case 79:
                            mVar.g = obtainStyledAttributes.getFloat(index, mVar.g);
                            break;
                        case 80:
                            lVar.f5766m0 = obtainStyledAttributes.getBoolean(index, lVar.f5766m0);
                            break;
                        case 81:
                            lVar.f5768n0 = obtainStyledAttributes.getBoolean(index, lVar.f5768n0);
                            break;
                        case 82:
                            mVar.f5786c = obtainStyledAttributes.getInteger(index, mVar.f5786c);
                            break;
                        case 83:
                            oVar.f5806i = n(obtainStyledAttributes, index, oVar.f5806i);
                            break;
                        case 84:
                            mVar.f5791j = obtainStyledAttributes.getInteger(index, mVar.f5791j);
                            break;
                        case 85:
                            mVar.f5790i = obtainStyledAttributes.getFloat(index, mVar.f5790i);
                            break;
                        case 86:
                            int i8 = obtainStyledAttributes.peekValue(index).type;
                            if (i8 == 1) {
                                int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                mVar.f5794m = resourceId;
                                if (resourceId == -1) {
                                    break;
                                } else {
                                    mVar.f5793l = -2;
                                    break;
                                }
                            } else if (i8 == 3) {
                                String string = obtainStyledAttributes.getString(index);
                                mVar.f5792k = string;
                                if (string.indexOf("/") > 0) {
                                    mVar.f5794m = obtainStyledAttributes.getResourceId(index, -1);
                                    mVar.f5793l = -2;
                                    break;
                                } else {
                                    mVar.f5793l = -1;
                                    break;
                                }
                            } else {
                                mVar.f5793l = obtainStyledAttributes.getInteger(index, mVar.f5794m);
                                break;
                            }
                        case 87:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 88:
                        case 89:
                        case 90:
                        default:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 91:
                            lVar.f5774r = n(obtainStyledAttributes, index, lVar.f5774r);
                            break;
                        case 92:
                            lVar.f5775s = n(obtainStyledAttributes, index, lVar.f5775s);
                            break;
                        case 93:
                            lVar.f5730M = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5730M);
                            break;
                        case 94:
                            lVar.f5737T = obtainStyledAttributes.getDimensionPixelSize(index, lVar.f5737T);
                            break;
                        case 95:
                            o(lVar, obtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            o(lVar, obtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            lVar.f5772p0 = obtainStyledAttributes.getInt(index, lVar.f5772p0);
                            break;
                    }
                    i6++;
                } else if (lVar.f5762k0 != null) {
                    lVar.f5760j0 = null;
                }
            }
        }
        obtainStyledAttributes.recycle();
        return kVar;
    }

    public static int n(TypedArray typedArray, int i6, int i7) {
        int resourceId = typedArray.getResourceId(i6, i7);
        if (resourceId == -1) {
            return typedArray.getInt(i6, -1);
        }
        return resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r8 == (-1)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(Object obj, TypedArray typedArray, int i6, int i7) {
        int dimensionPixelSize;
        if (obj != null) {
            int i8 = typedArray.peekValue(i6).type;
            boolean z5 = true;
            int i9 = 0;
            if (i8 != 3) {
                if (i8 != 5) {
                    dimensionPixelSize = typedArray.getInt(i6, 0);
                    if (dimensionPixelSize != -4) {
                        if (dimensionPixelSize != -3) {
                            if (dimensionPixelSize != -2) {
                            }
                        }
                        z5 = false;
                        if (obj instanceof d) {
                            d dVar = (d) obj;
                            if (i7 == 0) {
                                ((ViewGroup.MarginLayoutParams) dVar).width = i9;
                                dVar.f5639W = z5;
                                return;
                            } else {
                                ((ViewGroup.MarginLayoutParams) dVar).height = i9;
                                dVar.f5640X = z5;
                                return;
                            }
                        }
                        if (obj instanceof l) {
                            l lVar = (l) obj;
                            if (i7 == 0) {
                                lVar.f5748c = i9;
                                lVar.f5766m0 = z5;
                                return;
                            } else {
                                lVar.f5750d = i9;
                                lVar.f5768n0 = z5;
                                return;
                            }
                        }
                        if (obj instanceof j) {
                            j jVar = (j) obj;
                            if (i7 == 0) {
                                jVar.b(23, i9);
                                jVar.d(80, z5);
                                return;
                            } else {
                                jVar.b(21, i9);
                                jVar.d(81, z5);
                                return;
                            }
                        }
                        return;
                    }
                    i9 = -2;
                    if (obj instanceof d) {
                    }
                } else {
                    dimensionPixelSize = typedArray.getDimensionPixelSize(i6, 0);
                }
                i9 = dimensionPixelSize;
                z5 = false;
                if (obj instanceof d) {
                }
            } else {
                String string = typedArray.getString(i6);
                if (string != null) {
                    int indexOf = string.indexOf(61);
                    int length = string.length();
                    if (indexOf > 0 && indexOf < length - 1) {
                        String substring = string.substring(0, indexOf);
                        String substring2 = string.substring(indexOf + 1);
                        if (substring2.length() > 0) {
                            String trim = substring.trim();
                            String trim2 = substring2.trim();
                            if ("ratio".equalsIgnoreCase(trim)) {
                                if (obj instanceof d) {
                                    d dVar2 = (d) obj;
                                    if (i7 == 0) {
                                        ((ViewGroup.MarginLayoutParams) dVar2).width = 0;
                                    } else {
                                        ((ViewGroup.MarginLayoutParams) dVar2).height = 0;
                                    }
                                    p(dVar2, trim2);
                                    return;
                                }
                                if (obj instanceof l) {
                                    ((l) obj).f5782z = trim2;
                                    return;
                                } else {
                                    if (obj instanceof j) {
                                        ((j) obj).c(5, trim2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            try {
                                if ("weight".equalsIgnoreCase(trim)) {
                                    float parseFloat = Float.parseFloat(trim2);
                                    if (obj instanceof d) {
                                        d dVar3 = (d) obj;
                                        if (i7 == 0) {
                                            ((ViewGroup.MarginLayoutParams) dVar3).width = 0;
                                            dVar3.f5624H = parseFloat;
                                            return;
                                        } else {
                                            ((ViewGroup.MarginLayoutParams) dVar3).height = 0;
                                            dVar3.f5625I = parseFloat;
                                            return;
                                        }
                                    }
                                    if (obj instanceof l) {
                                        l lVar2 = (l) obj;
                                        if (i7 == 0) {
                                            lVar2.f5748c = 0;
                                            lVar2.f5739V = parseFloat;
                                            return;
                                        } else {
                                            lVar2.f5750d = 0;
                                            lVar2.f5738U = parseFloat;
                                            return;
                                        }
                                    }
                                    if (obj instanceof j) {
                                        j jVar2 = (j) obj;
                                        if (i7 == 0) {
                                            jVar2.b(23, 0);
                                            jVar2.a(39, parseFloat);
                                            return;
                                        } else {
                                            jVar2.b(21, 0);
                                            jVar2.a(40, parseFloat);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if ("parent".equalsIgnoreCase(trim)) {
                                    float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                                    if (obj instanceof d) {
                                        d dVar4 = (d) obj;
                                        if (i7 == 0) {
                                            ((ViewGroup.MarginLayoutParams) dVar4).width = 0;
                                            dVar4.f5634R = max;
                                            dVar4.f5628L = 2;
                                            return;
                                        } else {
                                            ((ViewGroup.MarginLayoutParams) dVar4).height = 0;
                                            dVar4.f5635S = max;
                                            dVar4.f5629M = 2;
                                            return;
                                        }
                                    }
                                    if (obj instanceof l) {
                                        l lVar3 = (l) obj;
                                        if (i7 == 0) {
                                            lVar3.f5748c = 0;
                                            lVar3.f5752e0 = max;
                                            lVar3.f5742Y = 2;
                                            return;
                                        } else {
                                            lVar3.f5750d = 0;
                                            lVar3.f0 = max;
                                            lVar3.f5743Z = 2;
                                            return;
                                        }
                                    }
                                    if (obj instanceof j) {
                                        j jVar3 = (j) obj;
                                        if (i7 == 0) {
                                            jVar3.b(23, 0);
                                            jVar3.b(54, 2);
                                        } else {
                                            jVar3.b(21, 0);
                                            jVar3.b(55, 2);
                                        }
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            }
        }
    }

    public static void p(d dVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            char c6 = 65535;
            int i6 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    c6 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    c6 = 1;
                }
                i6 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 >= 0 && indexOf2 < length - 1) {
                    String substring2 = str.substring(i6, indexOf2);
                    String substring3 = str.substring(indexOf2 + 1);
                    if (substring2.length() > 0 && substring3.length() > 0) {
                        float parseFloat = Float.parseFloat(substring2);
                        float parseFloat2 = Float.parseFloat(substring3);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (c6 == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    }
                } else {
                    String substring4 = str.substring(i6);
                    if (substring4.length() > 0) {
                        Float.parseFloat(substring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        dVar.f5623G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x005e. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, androidx.constraintlayout.widget.j] */
    public static void q(k kVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        ?? obj = new Object();
        obj.f5701a = new int[10];
        obj.f5702b = new int[10];
        int i6 = 0;
        obj.f5703c = 0;
        obj.f5704d = new int[10];
        obj.e = new float[10];
        obj.f5705f = 0;
        obj.g = new int[5];
        obj.f5706h = new String[5];
        obj.f5707i = 0;
        obj.f5708j = new int[4];
        obj.f5709k = new boolean[4];
        obj.f5710l = 0;
        kVar.f5716h = obj;
        m mVar = kVar.f5714d;
        mVar.f5784a = false;
        l lVar = kVar.e;
        lVar.f5746b = false;
        n nVar = kVar.f5713c;
        nVar.f5795a = false;
        o oVar = kVar.f5715f;
        oVar.f5800a = false;
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArray.getIndex(i7);
            int i8 = f5814j.get(index);
            SparseIntArray sparseIntArray = f5813i;
            switch (i8) {
                case 2:
                    obj.b(2, typedArray.getDimensionPixelSize(index, lVar.f5727J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    break;
                case 5:
                    obj.c(5, typedArray.getString(index));
                    break;
                case 6:
                    obj.b(6, typedArray.getDimensionPixelOffset(index, lVar.f5721D));
                    break;
                case 7:
                    obj.b(7, typedArray.getDimensionPixelOffset(index, lVar.f5722E));
                    break;
                case 8:
                    obj.b(8, typedArray.getDimensionPixelSize(index, lVar.f5728K));
                    break;
                case 11:
                    obj.b(11, typedArray.getDimensionPixelSize(index, lVar.f5734Q));
                    break;
                case 12:
                    obj.b(12, typedArray.getDimensionPixelSize(index, lVar.f5735R));
                    break;
                case 13:
                    obj.b(13, typedArray.getDimensionPixelSize(index, lVar.f5731N));
                    break;
                case 14:
                    obj.b(14, typedArray.getDimensionPixelSize(index, lVar.f5733P));
                    break;
                case 15:
                    obj.b(15, typedArray.getDimensionPixelSize(index, lVar.f5736S));
                    break;
                case 16:
                    obj.b(16, typedArray.getDimensionPixelSize(index, lVar.f5732O));
                    break;
                case 17:
                    obj.b(17, typedArray.getDimensionPixelOffset(index, lVar.e));
                    break;
                case 18:
                    obj.b(18, typedArray.getDimensionPixelOffset(index, lVar.f5753f));
                    break;
                case 19:
                    obj.a(19, typedArray.getFloat(index, lVar.g));
                    break;
                case 20:
                    obj.a(20, typedArray.getFloat(index, lVar.f5780x));
                    break;
                case C0898l7.zzm /* 21 */:
                    obj.b(21, typedArray.getLayoutDimension(index, lVar.f5750d));
                    break;
                case 22:
                    obj.b(22, f5812h[typedArray.getInt(index, nVar.f5796b)]);
                    break;
                case 23:
                    obj.b(23, typedArray.getLayoutDimension(index, lVar.f5748c));
                    break;
                case 24:
                    obj.b(24, typedArray.getDimensionPixelSize(index, lVar.f5724G));
                    break;
                case 27:
                    obj.b(27, typedArray.getInt(index, lVar.f5723F));
                    break;
                case 28:
                    obj.b(28, typedArray.getDimensionPixelSize(index, lVar.f5725H));
                    break;
                case 31:
                    obj.b(31, typedArray.getDimensionPixelSize(index, lVar.f5729L));
                    break;
                case 34:
                    obj.b(34, typedArray.getDimensionPixelSize(index, lVar.f5726I));
                    break;
                case 37:
                    obj.a(37, typedArray.getFloat(index, lVar.f5781y));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, kVar.f5711a);
                    kVar.f5711a = resourceId;
                    obj.b(38, resourceId);
                    break;
                case 39:
                    obj.a(39, typedArray.getFloat(index, lVar.f5739V));
                    break;
                case 40:
                    obj.a(40, typedArray.getFloat(index, lVar.f5738U));
                    break;
                case 41:
                    obj.b(41, typedArray.getInt(index, lVar.f5740W));
                    break;
                case 42:
                    obj.b(42, typedArray.getInt(index, lVar.f5741X));
                    break;
                case 43:
                    obj.a(43, typedArray.getFloat(index, nVar.f5798d));
                    break;
                case 44:
                    obj.d(44, true);
                    obj.a(44, typedArray.getDimension(index, oVar.f5811n));
                    break;
                case 45:
                    obj.a(45, typedArray.getFloat(index, oVar.f5802c));
                    break;
                case 46:
                    obj.a(46, typedArray.getFloat(index, oVar.f5803d));
                    break;
                case 47:
                    obj.a(47, typedArray.getFloat(index, oVar.e));
                    break;
                case 48:
                    obj.a(48, typedArray.getFloat(index, oVar.f5804f));
                    break;
                case 49:
                    obj.a(49, typedArray.getDimension(index, oVar.g));
                    break;
                case 50:
                    obj.a(50, typedArray.getDimension(index, oVar.f5805h));
                    break;
                case 51:
                    obj.a(51, typedArray.getDimension(index, oVar.f5807j));
                    break;
                case 52:
                    obj.a(52, typedArray.getDimension(index, oVar.f5808k));
                    break;
                case 53:
                    obj.a(53, typedArray.getDimension(index, oVar.f5809l));
                    break;
                case 54:
                    obj.b(54, typedArray.getInt(index, lVar.f5742Y));
                    break;
                case 55:
                    obj.b(55, typedArray.getInt(index, lVar.f5743Z));
                    break;
                case 56:
                    obj.b(56, typedArray.getDimensionPixelSize(index, lVar.f5745a0));
                    break;
                case 57:
                    obj.b(57, typedArray.getDimensionPixelSize(index, lVar.f5747b0));
                    break;
                case 58:
                    obj.b(58, typedArray.getDimensionPixelSize(index, lVar.f5749c0));
                    break;
                case 59:
                    obj.b(59, typedArray.getDimensionPixelSize(index, lVar.f5751d0));
                    break;
                case 60:
                    obj.a(60, typedArray.getFloat(index, oVar.f5801b));
                    break;
                case 62:
                    obj.b(62, typedArray.getDimensionPixelSize(index, lVar.f5719B));
                    break;
                case 63:
                    obj.a(63, typedArray.getFloat(index, lVar.f5720C));
                    break;
                case 64:
                    obj.b(64, n(typedArray, index, mVar.f5785b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        obj.c(65, typedArray.getString(index));
                    } else {
                        obj.c(65, C2162e.f24313c[typedArray.getInteger(index, i6)]);
                    }
                    break;
                case 66:
                    i6 = 0;
                    obj.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    obj.a(67, typedArray.getFloat(index, mVar.f5789h));
                    i6 = 0;
                    break;
                case 68:
                    obj.a(68, typedArray.getFloat(index, nVar.e));
                    i6 = 0;
                    break;
                case 69:
                    obj.a(69, typedArray.getFloat(index, 1.0f));
                    i6 = 0;
                    break;
                case 70:
                    obj.a(70, typedArray.getFloat(index, 1.0f));
                    i6 = 0;
                    break;
                case 71:
                    break;
                case 72:
                    obj.b(72, typedArray.getInt(index, lVar.f5754g0));
                    i6 = 0;
                    break;
                case 73:
                    obj.b(73, typedArray.getDimensionPixelSize(index, lVar.f5756h0));
                    i6 = 0;
                    break;
                case 74:
                    obj.c(74, typedArray.getString(index));
                    i6 = 0;
                    break;
                case 75:
                    obj.d(75, typedArray.getBoolean(index, lVar.f5770o0));
                    i6 = 0;
                    break;
                case 76:
                    obj.b(76, typedArray.getInt(index, mVar.e));
                    i6 = 0;
                    break;
                case 77:
                    obj.c(77, typedArray.getString(index));
                    i6 = 0;
                    break;
                case 78:
                    obj.b(78, typedArray.getInt(index, nVar.f5797c));
                    i6 = 0;
                    break;
                case 79:
                    obj.a(79, typedArray.getFloat(index, mVar.g));
                    i6 = 0;
                    break;
                case 80:
                    obj.d(80, typedArray.getBoolean(index, lVar.f5766m0));
                    i6 = 0;
                    break;
                case 81:
                    obj.d(81, typedArray.getBoolean(index, lVar.f5768n0));
                    i6 = 0;
                    break;
                case 82:
                    obj.b(82, typedArray.getInteger(index, mVar.f5786c));
                    i6 = 0;
                    break;
                case 83:
                    obj.b(83, n(typedArray, index, oVar.f5806i));
                    i6 = 0;
                    break;
                case 84:
                    obj.b(84, typedArray.getInteger(index, mVar.f5791j));
                    i6 = 0;
                    break;
                case 85:
                    obj.a(85, typedArray.getFloat(index, mVar.f5790i));
                    i6 = 0;
                    break;
                case 86:
                    int i9 = typedArray.peekValue(index).type;
                    if (i9 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        mVar.f5794m = resourceId2;
                        obj.b(89, resourceId2);
                        if (mVar.f5794m != -1) {
                            mVar.f5793l = -2;
                            obj.b(88, -2);
                        }
                    } else if (i9 == 3) {
                        String string = typedArray.getString(index);
                        mVar.f5792k = string;
                        obj.c(90, string);
                        if (mVar.f5792k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            mVar.f5794m = resourceId3;
                            obj.b(89, resourceId3);
                            mVar.f5793l = -2;
                            obj.b(88, -2);
                        } else {
                            mVar.f5793l = -1;
                            obj.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, mVar.f5794m);
                        mVar.f5793l = integer;
                        obj.b(88, integer);
                    }
                    i6 = 0;
                    break;
                case 87:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    break;
                case 93:
                    obj.b(93, typedArray.getDimensionPixelSize(index, lVar.f5730M));
                    break;
                case 94:
                    obj.b(94, typedArray.getDimensionPixelSize(index, lVar.f5737T));
                    break;
                case 95:
                    o(obj, typedArray, index, i6);
                    break;
                case 96:
                    o(obj, typedArray, index, 1);
                    break;
                case 97:
                    obj.b(97, typedArray.getInt(index, lVar.f5772p0));
                    break;
                case 98:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId4 = typedArray.getResourceId(index, kVar.f5711a);
                        kVar.f5711a = resourceId4;
                        if (resourceId4 == -1) {
                            kVar.f5712b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        kVar.f5712b = typedArray.getString(index);
                    } else {
                        kVar.f5711a = typedArray.getResourceId(index, kVar.f5711a);
                    }
                    break;
                case 99:
                    obj.d(99, typedArray.getBoolean(index, lVar.f5755h));
                    break;
            }
        }
    }

    public static String s(int i6) {
        switch (i6) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(MotionLayout motionLayout) {
        k kVar;
        int childCount = motionLayout.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = motionLayout.getChildAt(i6);
            int id = childAt.getId();
            HashMap hashMap = this.g;
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                com.bumptech.glide.d.v(childAt);
            } else {
                if (this.f5819f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (hashMap.containsKey(Integer.valueOf(id)) && (kVar = (k) hashMap.get(Integer.valueOf(id))) != null) {
                    a.e(childAt, kVar.g);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = this.g;
        HashSet hashSet = new HashSet(hashMap.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout.getChildAt(i6);
            int id = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                com.bumptech.glide.d.v(childAt);
            } else {
                if (this.f5819f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && hashMap.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    k kVar = (k) hashMap.get(Integer.valueOf(id));
                    if (kVar != null) {
                        if (childAt instanceof Barrier) {
                            l lVar = kVar.e;
                            lVar.f5758i0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(lVar.f5754g0);
                            barrier.setMargin(lVar.f5756h0);
                            barrier.setAllowsGoneWidget(lVar.f5770o0);
                            int[] iArr = lVar.f5760j0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = lVar.f5762k0;
                                if (str != null) {
                                    int[] h6 = h(barrier, str);
                                    lVar.f5760j0 = h6;
                                    barrier.setReferencedIds(h6);
                                }
                            }
                        }
                        d dVar = (d) childAt.getLayoutParams();
                        dVar.a();
                        kVar.b(dVar);
                        a.e(childAt, kVar.g);
                        childAt.setLayoutParams(dVar);
                        n nVar = kVar.f5713c;
                        if (nVar.f5797c == 0) {
                            childAt.setVisibility(nVar.f5796b);
                        }
                        childAt.setAlpha(nVar.f5798d);
                        o oVar = kVar.f5715f;
                        childAt.setRotation(oVar.f5801b);
                        childAt.setRotationX(oVar.f5802c);
                        childAt.setRotationY(oVar.f5803d);
                        childAt.setScaleX(oVar.e);
                        childAt.setScaleY(oVar.f5804f);
                        if (oVar.f5806i != -1) {
                            if (((View) childAt.getParent()).findViewById(oVar.f5806i) != null) {
                                float bottom = (r7.getBottom() + r7.getTop()) / 2.0f;
                                float right = (r7.getRight() + r7.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - childAt.getLeft());
                                    childAt.setPivotY(bottom - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(oVar.g)) {
                                childAt.setPivotX(oVar.g);
                            }
                            if (!Float.isNaN(oVar.f5805h)) {
                                childAt.setPivotY(oVar.f5805h);
                            }
                        }
                        childAt.setTranslationX(oVar.f5807j);
                        childAt.setTranslationY(oVar.f5808k);
                        childAt.setTranslationZ(oVar.f5809l);
                        if (oVar.f5810m) {
                            childAt.setElevation(oVar.f5811n);
                        }
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            k kVar2 = (k) hashMap.get(num);
            if (kVar2 != null) {
                l lVar2 = kVar2.e;
                if (lVar2.f5758i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = lVar2.f5760j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = lVar2.f5762k0;
                        if (str2 != null) {
                            int[] h7 = h(barrier2, str2);
                            lVar2.f5760j0 = h7;
                            barrier2.setReferencedIds(h7);
                        }
                    }
                    barrier2.setType(lVar2.f5754g0);
                    barrier2.setMargin(lVar2.f5756h0);
                    d generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.f();
                    kVar2.b(generateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, generateDefaultLayoutParams);
                }
                if (lVar2.f5744a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    d generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    kVar2.b(generateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, generateDefaultLayoutParams2);
                }
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt2 = constraintLayout.getChildAt(i7);
            if (childAt2 instanceof b) {
                ((b) childAt2).getClass();
            }
        }
    }

    public final void e(ConstraintLayout constraintLayout) {
        p pVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = pVar.g;
        hashMap.clear();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = constraintLayout.getChildAt(i6);
            d dVar = (d) childAt.getLayoutParams();
            int id = childAt.getId();
            if (pVar.f5819f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new k());
            }
            k kVar = (k) hashMap.get(Integer.valueOf(id));
            if (kVar != null) {
                HashMap hashMap2 = pVar.e;
                HashMap hashMap3 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : hashMap2.keySet()) {
                    a aVar = (a) hashMap2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            hashMap3.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            hashMap3.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                }
                kVar.g = hashMap3;
                k.a(kVar, id, dVar);
                int visibility = childAt.getVisibility();
                n nVar = kVar.f5713c;
                nVar.f5796b = visibility;
                nVar.f5798d = childAt.getAlpha();
                float rotation = childAt.getRotation();
                o oVar = kVar.f5715f;
                oVar.f5801b = rotation;
                oVar.f5802c = childAt.getRotationX();
                oVar.f5803d = childAt.getRotationY();
                oVar.e = childAt.getScaleX();
                oVar.f5804f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    oVar.g = pivotX;
                    oVar.f5805h = pivotY;
                }
                oVar.f5807j = childAt.getTranslationX();
                oVar.f5808k = childAt.getTranslationY();
                oVar.f5809l = childAt.getTranslationZ();
                if (oVar.f5810m) {
                    oVar.f5811n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    l lVar = kVar.e;
                    lVar.f5770o0 = allowsGoneWidget;
                    lVar.f5760j0 = barrier.getReferencedIds();
                    lVar.f5754g0 = barrier.getType();
                    lVar.f5756h0 = barrier.getMargin();
                }
            }
            i6++;
            pVar = this;
        }
    }

    public final void f(p pVar) {
        HashMap hashMap = this.g;
        hashMap.clear();
        for (Integer num : pVar.g.keySet()) {
            k kVar = (k) pVar.g.get(num);
            if (kVar != null) {
                hashMap.put(num, kVar.clone());
            }
        }
    }

    public final void g(int i6, int i7, int i8) {
        HashMap hashMap = this.g;
        if (!hashMap.containsKey(Integer.valueOf(i6))) {
            hashMap.put(Integer.valueOf(i6), new k());
        }
        k kVar = (k) hashMap.get(Integer.valueOf(i6));
        if (kVar == null) {
            return;
        }
        l lVar = kVar.e;
        switch (i7) {
            case 1:
                if (i8 == 1) {
                    lVar.f5757i = 0;
                    lVar.f5759j = -1;
                } else if (i8 == 2) {
                    lVar.f5759j = 0;
                    lVar.f5757i = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + s(i8) + " undefined");
                }
                lVar.f5724G = 0;
                return;
            case 2:
                if (i8 == 1) {
                    lVar.f5761k = 0;
                    lVar.f5763l = -1;
                } else if (i8 == 2) {
                    lVar.f5763l = 0;
                    lVar.f5761k = -1;
                } else {
                    throw new IllegalArgumentException("right to " + s(i8) + " undefined");
                }
                lVar.f5725H = 0;
                return;
            case 3:
                if (i8 == 3) {
                    lVar.f5765m = 0;
                    lVar.f5767n = -1;
                    lVar.f5773q = -1;
                    lVar.f5774r = -1;
                    lVar.f5775s = -1;
                } else if (i8 == 4) {
                    lVar.f5767n = 0;
                    lVar.f5765m = -1;
                    lVar.f5773q = -1;
                    lVar.f5774r = -1;
                    lVar.f5775s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + s(i8) + " undefined");
                }
                lVar.f5726I = 0;
                return;
            case 4:
                if (i8 == 4) {
                    lVar.f5771p = 0;
                    lVar.f5769o = -1;
                    lVar.f5773q = -1;
                    lVar.f5774r = -1;
                    lVar.f5775s = -1;
                } else if (i8 == 3) {
                    lVar.f5769o = 0;
                    lVar.f5771p = -1;
                    lVar.f5773q = -1;
                    lVar.f5774r = -1;
                    lVar.f5775s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + s(i8) + " undefined");
                }
                lVar.f5727J = 0;
                return;
            case 5:
                if (i8 == 5) {
                    lVar.f5773q = 0;
                    lVar.f5771p = -1;
                    lVar.f5769o = -1;
                    lVar.f5765m = -1;
                    lVar.f5767n = -1;
                    return;
                }
                if (i8 == 3) {
                    lVar.f5774r = 0;
                    lVar.f5771p = -1;
                    lVar.f5769o = -1;
                    lVar.f5765m = -1;
                    lVar.f5767n = -1;
                    return;
                }
                if (i8 == 4) {
                    lVar.f5775s = 0;
                    lVar.f5771p = -1;
                    lVar.f5769o = -1;
                    lVar.f5765m = -1;
                    lVar.f5767n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + s(i8) + " undefined");
            case 6:
                if (i8 == 6) {
                    lVar.f5777u = 0;
                    lVar.f5776t = -1;
                } else if (i8 == 7) {
                    lVar.f5776t = 0;
                    lVar.f5777u = -1;
                } else {
                    throw new IllegalArgumentException("right to " + s(i8) + " undefined");
                }
                lVar.f5729L = 0;
                return;
            case 7:
                if (i8 == 7) {
                    lVar.f5779w = 0;
                    lVar.f5778v = -1;
                } else if (i8 == 6) {
                    lVar.f5778v = 0;
                    lVar.f5779w = -1;
                } else {
                    throw new IllegalArgumentException("right to " + s(i8) + " undefined");
                }
                lVar.f5728K = 0;
                return;
            default:
                throw new IllegalArgumentException(s(i7) + " to " + s(i8) + " unknown");
        }
    }

    public final k j(int i6) {
        HashMap hashMap = this.g;
        if (!hashMap.containsKey(Integer.valueOf(i6))) {
            hashMap.put(Integer.valueOf(i6), new k());
        }
        return (k) hashMap.get(Integer.valueOf(i6));
    }

    public final k k(int i6) {
        HashMap hashMap = this.g;
        if (hashMap.containsKey(Integer.valueOf(i6))) {
            return (k) hashMap.get(Integer.valueOf(i6));
        }
        return null;
    }

    public final void l(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    k i7 = i(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        i7.e.f5744a = true;
                    }
                    this.g.put(Integer.valueOf(i7.f5711a), i7);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01c8, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            k kVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    char c6 = 65535;
                    if (eventType != 2) {
                        if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        c6 = 3;
                                        break;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        c6 = 1;
                                        break;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        c6 = 2;
                                        break;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        c6 = 0;
                                        break;
                                    }
                                    break;
                            }
                            if (c6 != 0) {
                                if (c6 == 1 || c6 == 2 || c6 == 3) {
                                    this.g.put(Integer.valueOf(kVar.f5711a), kVar);
                                    kVar = null;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        String name = xmlResourceParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (name.equals("Layout")) {
                                    c6 = 6;
                                    break;
                                }
                                break;
                            case -1984451626:
                                if (name.equals("Motion")) {
                                    c6 = 7;
                                    break;
                                }
                                break;
                            case -1962203927:
                                if (name.equals("ConstraintOverride")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case -1269513683:
                                if (name.equals("PropertySet")) {
                                    c6 = 4;
                                    break;
                                }
                                break;
                            case -1238332596:
                                if (name.equals("Transform")) {
                                    c6 = 5;
                                    break;
                                }
                                break;
                            case -71750448:
                                if (name.equals("Guideline")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case 366511058:
                                if (name.equals("CustomMethod")) {
                                    c6 = '\t';
                                    break;
                                }
                                break;
                            case 1331510167:
                                if (name.equals("Barrier")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                            case 1791837707:
                                if (name.equals("CustomAttribute")) {
                                    c6 = '\b';
                                    break;
                                }
                                break;
                            case 1803088381:
                                if (name.equals("Constraint")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                        }
                        switch (c6) {
                            case 0:
                                kVar = i(context, Xml.asAttributeSet(xmlResourceParser), false);
                                break;
                            case 1:
                                kVar = i(context, Xml.asAttributeSet(xmlResourceParser), true);
                                break;
                            case 2:
                                kVar = i(context, Xml.asAttributeSet(xmlResourceParser), false);
                                l lVar = kVar.e;
                                lVar.f5744a = true;
                                lVar.f5746b = true;
                                break;
                            case 3:
                                kVar = i(context, Xml.asAttributeSet(xmlResourceParser), false);
                                kVar.e.f5758i0 = 1;
                                break;
                            case 4:
                                if (kVar != null) {
                                    kVar.f5713c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                            case 5:
                                if (kVar != null) {
                                    kVar.f5715f.b(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                            case 6:
                                if (kVar != null) {
                                    kVar.e.b(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                            case 7:
                                if (kVar != null) {
                                    kVar.f5714d.b(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                            case '\b':
                            case '\t':
                                if (kVar != null) {
                                    a.d(context, xmlResourceParser, kVar.g);
                                    break;
                                } else {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                        }
                    }
                } else {
                    xmlResourceParser.getName();
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public final void r(int i6, int i7) {
        k j6 = j(R.id.search_box_apps_library);
        switch (i6) {
            case 1:
                j6.e.f5724G = i7;
                return;
            case 2:
                j6.e.f5725H = i7;
                return;
            case 3:
                j6.e.f5726I = i7;
                return;
            case 4:
                j6.e.f5727J = i7;
                return;
            case 5:
                j6.e.f5730M = i7;
                return;
            case 6:
                j6.e.f5729L = i7;
                return;
            case 7:
                j6.e.f5728K = i7;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }
}
