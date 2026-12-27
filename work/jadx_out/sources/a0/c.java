package a0;

import com.google.android.gms.internal.ads.Up;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f4526a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4527b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4528c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f4529d;

    public c(byte[] bArr, int i6, int i7) {
        this(-1L, bArr, i6, i7);
    }

    public static c a(long j6, ByteOrder byteOrder) {
        long[] jArr = {j6};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f4538C[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new c(wrap.array(), 4, 1);
    }

    public static c b(e eVar, ByteOrder byteOrder) {
        e[] eVarArr = {eVar};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f4538C[5]]);
        wrap.order(byteOrder);
        e eVar2 = eVarArr[0];
        wrap.putInt((int) eVar2.f4534a);
        wrap.putInt((int) eVar2.f4535b);
        return new c(wrap.array(), 5, 1);
    }

    public static c c(int i6, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[g.f4538C[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i6}[0]);
        return new c(wrap.array(), 3, 1);
    }

    public final double d(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g != null) {
            if (g instanceof String) {
                return Double.parseDouble((String) g);
            }
            if (g instanceof long[]) {
                if (((long[]) g).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (g instanceof int[]) {
                if (((int[]) g).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (g instanceof double[]) {
                double[] dArr = (double[]) g;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (g instanceof e[]) {
                e[] eVarArr = (e[]) g;
                if (eVarArr.length == 1) {
                    e eVar = eVarArr[0];
                    return eVar.f4534a / eVar.f4535b;
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }
        throw new NumberFormatException("NULL can't be converted to a double value");
    }

    public final int e(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g != null) {
            if (g instanceof String) {
                return Integer.parseInt((String) g);
            }
            if (g instanceof long[]) {
                long[] jArr = (long[]) g;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (g instanceof int[]) {
                int[] iArr = (int[]) g;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }
        throw new NumberFormatException("NULL can't be converted to a integer value");
    }

    public final String f(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g != null) {
            if (g instanceof String) {
                return (String) g;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            if (g instanceof long[]) {
                long[] jArr = (long[]) g;
                while (i6 < jArr.length) {
                    sb.append(jArr[i6]);
                    i6++;
                    if (i6 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (g instanceof int[]) {
                int[] iArr = (int[]) g;
                while (i6 < iArr.length) {
                    sb.append(iArr[i6]);
                    i6++;
                    if (i6 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (g instanceof double[]) {
                double[] dArr = (double[]) g;
                while (i6 < dArr.length) {
                    sb.append(dArr[i6]);
                    i6++;
                    if (i6 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (g instanceof e[]) {
                e[] eVarArr = (e[]) g;
                while (i6 < eVarArr.length) {
                    sb.append(eVarArr[i6].f4534a);
                    sb.append('/');
                    sb.append(eVarArr[i6].f4535b);
                    i6++;
                    if (i6 != eVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:83|(2:85|(2:86|(2:88|(2:91|92)(1:90))(2:93|94)))|95|(2:97|(6:106|107|108|109|110|111)(3:99|(2:101|102)(2:104|105)|103))|114|108|109|110|111) */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v18, types: [long[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v19, types: [a0.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v20, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v21, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [a0.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v23, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v24, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable g(ByteOrder byteOrder) {
        b bVar;
        byte b2;
        int i6 = 0;
        byte[] bArr = this.f4529d;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (IOException unused) {
                return null;
            }
            try {
                bVar.f4523m = byteOrder;
                int i7 = this.f4526a;
                int i8 = this.f4527b;
                switch (i7) {
                    case 1:
                    case 6:
                        if (bArr.length == 1 && (b2 = bArr[0]) >= 0 && b2 <= 1) {
                            String str = new String(new char[]{(char) (b2 + 48)});
                            try {
                                bVar.close();
                            } catch (IOException unused2) {
                            }
                            return str;
                        }
                        String str2 = new String(bArr, g.f4547L);
                        try {
                            bVar.close();
                        } catch (IOException unused3) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (i8 >= g.f4539D.length) {
                            int i9 = 0;
                            while (true) {
                                byte[] bArr2 = g.f4539D;
                                if (i9 < bArr2.length) {
                                    if (bArr[i9] == bArr2[i9]) {
                                        i9++;
                                    }
                                } else {
                                    i6 = bArr2.length;
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        while (i6 < i8) {
                            byte b6 = bArr[i6];
                            if (b6 != 0) {
                                if (b6 >= 32) {
                                    sb.append((char) b6);
                                } else {
                                    sb.append('?');
                                }
                                i6++;
                            } else {
                                String sb2 = sb.toString();
                                bVar.close();
                                return sb2;
                            }
                        }
                        String sb22 = sb.toString();
                        bVar.close();
                        return sb22;
                    case 3:
                        ?? r13 = new int[i8];
                        while (i6 < i8) {
                            r13[i6] = bVar.readUnsignedShort();
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused4) {
                        }
                        return r13;
                    case 4:
                        ?? r132 = new long[i8];
                        while (i6 < i8) {
                            r132[i6] = bVar.readInt() & 4294967295L;
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused5) {
                        }
                        return r132;
                    case 5:
                        ?? r133 = new e[i8];
                        while (i6 < i8) {
                            r133[i6] = new e(bVar.readInt() & 4294967295L, bVar.readInt() & 4294967295L);
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused6) {
                        }
                        return r133;
                    case 8:
                        ?? r134 = new int[i8];
                        while (i6 < i8) {
                            r134[i6] = bVar.readShort();
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused7) {
                        }
                        return r134;
                    case 9:
                        ?? r135 = new int[i8];
                        while (i6 < i8) {
                            r135[i6] = bVar.readInt();
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused8) {
                        }
                        return r135;
                    case 10:
                        ?? r136 = new e[i8];
                        while (i6 < i8) {
                            r136[i6] = new e(bVar.readInt(), bVar.readInt());
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused9) {
                        }
                        return r136;
                    case 11:
                        ?? r137 = new double[i8];
                        while (i6 < i8) {
                            r137[i6] = bVar.readFloat();
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused10) {
                        }
                        return r137;
                    case 12:
                        ?? r138 = new double[i8];
                        while (i6 < i8) {
                            r138[i6] = bVar.readDouble();
                            i6++;
                        }
                        try {
                            bVar.close();
                        } catch (IOException unused11) {
                        }
                        return r138;
                    default:
                        bVar.close();
                        return null;
                }
            } catch (IOException unused12) {
                if (bVar != null) {
                    bVar.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bVar2 = bVar;
                if (bVar2 != null) {
                    try {
                        bVar2.close();
                    } catch (IOException unused13) {
                    }
                }
                throw th;
            }
        } catch (IOException unused14) {
            bVar = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(g.f4537B[this.f4526a]);
        sb.append(", data length:");
        return Up.p(sb, this.f4529d.length, ")");
    }

    public c(long j6, byte[] bArr, int i6, int i7) {
        this.f4526a = i6;
        this.f4527b = i7;
        this.f4528c = j6;
        this.f4529d = bArr;
    }
}
