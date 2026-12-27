package androidx.constraintlayout.widget;

import com.google.android.gms.internal.ads.C0898l7;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public int[] f5701a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f5702b;

    /* renamed from: c, reason: collision with root package name */
    public int f5703c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f5704d;
    public float[] e;

    /* renamed from: f, reason: collision with root package name */
    public int f5705f;
    public int[] g;

    /* renamed from: h, reason: collision with root package name */
    public String[] f5706h;

    /* renamed from: i, reason: collision with root package name */
    public int f5707i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f5708j;

    /* renamed from: k, reason: collision with root package name */
    public boolean[] f5709k;

    /* renamed from: l, reason: collision with root package name */
    public int f5710l;

    public final void a(int i6, float f6) {
        int i7 = this.f5705f;
        int[] iArr = this.f5704d;
        if (i7 >= iArr.length) {
            this.f5704d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.e;
            this.e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f5704d;
        int i8 = this.f5705f;
        iArr2[i8] = i6;
        float[] fArr2 = this.e;
        this.f5705f = i8 + 1;
        fArr2[i8] = f6;
    }

    public final void b(int i6, int i7) {
        int i8 = this.f5703c;
        int[] iArr = this.f5701a;
        if (i8 >= iArr.length) {
            this.f5701a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f5702b;
            this.f5702b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f5701a;
        int i9 = this.f5703c;
        iArr3[i9] = i6;
        int[] iArr4 = this.f5702b;
        this.f5703c = i9 + 1;
        iArr4[i9] = i7;
    }

    public final void c(int i6, String str) {
        int i7 = this.f5707i;
        int[] iArr = this.g;
        if (i7 >= iArr.length) {
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f5706h;
            this.f5706h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.g;
        int i8 = this.f5707i;
        iArr2[i8] = i6;
        String[] strArr2 = this.f5706h;
        this.f5707i = i8 + 1;
        strArr2[i8] = str;
    }

    public final void d(int i6, boolean z5) {
        int i7 = this.f5710l;
        int[] iArr = this.f5708j;
        if (i7 >= iArr.length) {
            this.f5708j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f5709k;
            this.f5709k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f5708j;
        int i8 = this.f5710l;
        iArr2[i8] = i6;
        boolean[] zArr2 = this.f5709k;
        this.f5710l = i8 + 1;
        zArr2[i8] = z5;
    }

    public final void e(k kVar) {
        for (int i6 = 0; i6 < this.f5703c; i6++) {
            int i7 = this.f5701a[i6];
            int i8 = this.f5702b[i6];
            if (i7 != 6) {
                if (i7 != 7) {
                    if (i7 != 8) {
                        if (i7 != 27) {
                            if (i7 != 28) {
                                if (i7 != 41) {
                                    if (i7 != 42) {
                                        if (i7 != 61) {
                                            if (i7 != 62) {
                                                if (i7 != 72) {
                                                    if (i7 != 73) {
                                                        if (i7 != 88) {
                                                            if (i7 != 89) {
                                                                if (i7 != 2) {
                                                                    if (i7 != 31) {
                                                                        if (i7 != 34) {
                                                                            if (i7 != 38) {
                                                                                if (i7 != 64) {
                                                                                    if (i7 != 66) {
                                                                                        if (i7 != 76) {
                                                                                            if (i7 != 78) {
                                                                                                if (i7 != 97) {
                                                                                                    if (i7 != 93) {
                                                                                                        if (i7 != 94) {
                                                                                                            switch (i7) {
                                                                                                                case 11:
                                                                                                                    kVar.e.f5734Q = i8;
                                                                                                                    break;
                                                                                                                case 12:
                                                                                                                    kVar.e.f5735R = i8;
                                                                                                                    break;
                                                                                                                case 13:
                                                                                                                    kVar.e.f5731N = i8;
                                                                                                                    break;
                                                                                                                case 14:
                                                                                                                    kVar.e.f5733P = i8;
                                                                                                                    break;
                                                                                                                case 15:
                                                                                                                    kVar.e.f5736S = i8;
                                                                                                                    break;
                                                                                                                case 16:
                                                                                                                    kVar.e.f5732O = i8;
                                                                                                                    break;
                                                                                                                case 17:
                                                                                                                    kVar.e.e = i8;
                                                                                                                    break;
                                                                                                                case 18:
                                                                                                                    kVar.e.f5753f = i8;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    switch (i7) {
                                                                                                                        case C0898l7.zzm /* 21 */:
                                                                                                                            kVar.e.f5750d = i8;
                                                                                                                            break;
                                                                                                                        case 22:
                                                                                                                            kVar.f5713c.f5796b = i8;
                                                                                                                            break;
                                                                                                                        case 23:
                                                                                                                            kVar.e.f5748c = i8;
                                                                                                                            break;
                                                                                                                        case 24:
                                                                                                                            kVar.e.f5724G = i8;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            switch (i7) {
                                                                                                                                case 54:
                                                                                                                                    kVar.e.f5742Y = i8;
                                                                                                                                    break;
                                                                                                                                case 55:
                                                                                                                                    kVar.e.f5743Z = i8;
                                                                                                                                    break;
                                                                                                                                case 56:
                                                                                                                                    kVar.e.f5745a0 = i8;
                                                                                                                                    break;
                                                                                                                                case 57:
                                                                                                                                    kVar.e.f5747b0 = i8;
                                                                                                                                    break;
                                                                                                                                case 58:
                                                                                                                                    kVar.e.f5749c0 = i8;
                                                                                                                                    break;
                                                                                                                                case 59:
                                                                                                                                    kVar.e.f5751d0 = i8;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    switch (i7) {
                                                                                                                                        case 82:
                                                                                                                                            kVar.f5714d.f5786c = i8;
                                                                                                                                            break;
                                                                                                                                        case 83:
                                                                                                                                            kVar.f5715f.f5806i = i8;
                                                                                                                                            break;
                                                                                                                                        case 84:
                                                                                                                                            kVar.f5714d.f5791j = i8;
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                            }
                                                                                                                    }
                                                                                                            }
                                                                                                        } else {
                                                                                                            kVar.e.f5737T = i8;
                                                                                                        }
                                                                                                    } else {
                                                                                                        kVar.e.f5730M = i8;
                                                                                                    }
                                                                                                } else {
                                                                                                    kVar.e.f5772p0 = i8;
                                                                                                }
                                                                                            } else {
                                                                                                kVar.f5713c.f5797c = i8;
                                                                                            }
                                                                                        } else {
                                                                                            kVar.f5714d.e = i8;
                                                                                        }
                                                                                    } else {
                                                                                        kVar.f5714d.f5788f = i8;
                                                                                    }
                                                                                } else {
                                                                                    kVar.f5714d.f5785b = i8;
                                                                                }
                                                                            } else {
                                                                                kVar.f5711a = i8;
                                                                            }
                                                                        } else {
                                                                            kVar.e.f5726I = i8;
                                                                        }
                                                                    } else {
                                                                        kVar.e.f5729L = i8;
                                                                    }
                                                                } else {
                                                                    kVar.e.f5727J = i8;
                                                                }
                                                            } else {
                                                                kVar.f5714d.f5794m = i8;
                                                            }
                                                        } else {
                                                            kVar.f5714d.f5793l = i8;
                                                        }
                                                    } else {
                                                        kVar.e.f5756h0 = i8;
                                                    }
                                                } else {
                                                    kVar.e.f5754g0 = i8;
                                                }
                                            } else {
                                                kVar.e.f5719B = i8;
                                            }
                                        } else {
                                            kVar.e.f5718A = i8;
                                        }
                                    } else {
                                        kVar.e.f5741X = i8;
                                    }
                                } else {
                                    kVar.e.f5740W = i8;
                                }
                            } else {
                                kVar.e.f5725H = i8;
                            }
                        } else {
                            kVar.e.f5723F = i8;
                        }
                    } else {
                        kVar.e.f5728K = i8;
                    }
                } else {
                    kVar.e.f5722E = i8;
                }
            } else {
                kVar.e.f5721D = i8;
            }
        }
        for (int i9 = 0; i9 < this.f5705f; i9++) {
            int i10 = this.f5704d[i9];
            float f6 = this.e[i9];
            if (i10 != 19) {
                if (i10 != 20) {
                    if (i10 != 37) {
                        if (i10 != 60) {
                            if (i10 != 63) {
                                if (i10 != 79) {
                                    if (i10 != 85) {
                                        if (i10 != 39) {
                                            if (i10 != 40) {
                                                switch (i10) {
                                                    case 43:
                                                        kVar.f5713c.f5798d = f6;
                                                        break;
                                                    case 44:
                                                        o oVar = kVar.f5715f;
                                                        oVar.f5811n = f6;
                                                        oVar.f5810m = true;
                                                        break;
                                                    case 45:
                                                        kVar.f5715f.f5802c = f6;
                                                        break;
                                                    case 46:
                                                        kVar.f5715f.f5803d = f6;
                                                        break;
                                                    case 47:
                                                        kVar.f5715f.e = f6;
                                                        break;
                                                    case 48:
                                                        kVar.f5715f.f5804f = f6;
                                                        break;
                                                    case 49:
                                                        kVar.f5715f.g = f6;
                                                        break;
                                                    case 50:
                                                        kVar.f5715f.f5805h = f6;
                                                        break;
                                                    case 51:
                                                        kVar.f5715f.f5807j = f6;
                                                        break;
                                                    case 52:
                                                        kVar.f5715f.f5808k = f6;
                                                        break;
                                                    case 53:
                                                        kVar.f5715f.f5809l = f6;
                                                        break;
                                                    default:
                                                        switch (i10) {
                                                            case 67:
                                                                kVar.f5714d.f5789h = f6;
                                                                break;
                                                            case 68:
                                                                kVar.f5713c.e = f6;
                                                                break;
                                                            case 69:
                                                                kVar.e.f5752e0 = f6;
                                                                break;
                                                            case 70:
                                                                kVar.e.f0 = f6;
                                                                break;
                                                        }
                                                }
                                            } else {
                                                kVar.e.f5738U = f6;
                                            }
                                        } else {
                                            kVar.e.f5739V = f6;
                                        }
                                    } else {
                                        kVar.f5714d.f5790i = f6;
                                    }
                                } else {
                                    kVar.f5714d.g = f6;
                                }
                            } else {
                                kVar.e.f5720C = f6;
                            }
                        } else {
                            kVar.f5715f.f5801b = f6;
                        }
                    } else {
                        kVar.e.f5781y = f6;
                    }
                } else {
                    kVar.e.f5780x = f6;
                }
            } else {
                kVar.e.g = f6;
            }
        }
        for (int i11 = 0; i11 < this.f5707i; i11++) {
            int i12 = this.g[i11];
            String str = this.f5706h[i11];
            if (i12 != 5) {
                if (i12 != 65) {
                    if (i12 != 74) {
                        if (i12 != 77) {
                            if (i12 == 90) {
                                kVar.f5714d.f5792k = str;
                            }
                        } else {
                            kVar.e.f5764l0 = str;
                        }
                    } else {
                        l lVar = kVar.e;
                        lVar.f5762k0 = str;
                        lVar.f5760j0 = null;
                    }
                } else {
                    kVar.f5714d.f5787d = str;
                }
            } else {
                kVar.e.f5782z = str;
            }
        }
        for (int i13 = 0; i13 < this.f5710l; i13++) {
            int i14 = this.f5708j[i13];
            boolean z5 = this.f5709k[i13];
            if (i14 != 44) {
                if (i14 != 75) {
                    if (i14 != 80) {
                        if (i14 == 81) {
                            kVar.e.f5768n0 = z5;
                        }
                    } else {
                        kVar.e.f5766m0 = z5;
                    }
                } else {
                    kVar.e.f5770o0 = z5;
                }
            } else {
                kVar.f5715f.f5810m = z5;
            }
        }
    }
}
