package c1;

import android.util.SparseIntArray;
/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: a  reason: collision with root package name */
    public final int f338a;

    /* renamed from: b  reason: collision with root package name */
    public final SparseIntArray f339b = new SparseIntArray();

    /* renamed from: c  reason: collision with root package name */
    public final int f340c;

    /* renamed from: d  reason: collision with root package name */
    public final int f341d;

    /* renamed from: e  reason: collision with root package name */
    public final int f342e;

    /* renamed from: f  reason: collision with root package name */
    public final String f343f;

    /* renamed from: g  reason: collision with root package name */
    public final int f344g;

    /* renamed from: h  reason: collision with root package name */
    public final char f345h;

    public c(int i2) {
        this.f338a = i2;
        if (i2 == 1) {
            this.f340c = 0;
            this.f341d = 2;
            this.f342e = 1;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 0;
            this.f345h = '#';
            g(1, "break,continue,do,else,for,if,return,while,auto,case,const,default,enum,extern,goto,inline,register,signed,sizeof,static,struct,switch,typedef,union,unsigned,void,volatile,char,double,short,int,long,float,uint,ulong,catch,class,delete,import,new,operator,private,protected,public,this,throw,try,typeof");
            g(1, "alignof,align_union,asm,axiom,bool,concept,concept_map,const_cast,constexpr,decltype,delegate,dynamic_cast,explicit,export,friend,generic,late_check,mutable,namespace,nullptr,property,reinterpret_cast,static_assert,static_cast,template,typeid,typename,using,virtual,where,DIR,FILE,");
            g(6, "true,false,NULL,nullptr");
        } else if (i2 == 2) {
            this.f340c = 0;
            this.f341d = 2;
            this.f342e = 1;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 0;
            this.f345h = '@';
            g(1, "break,continue,do,else,for,if,return,while,auto,case,const,default,enum,extern,goto,inline,register,signed,sizeof,static,struct,switch,typedef,union,unsigned,void,volatile,char,double,short,int,long,float,uint,ulong,catch,class,delete,import,new,operator,private,protected,public,this,throw,try,typeof");
            g(1, "abstract,assert,boolean,byte,extends,final,finally,implements,import,instanceof,interface,null,native,package,strictfp,super,synchronized,throws,transient");
            g(6, "true,false,null");
        } else if (i2 == 3) {
            this.f340c = 0;
            this.f341d = 2;
            this.f342e = 1;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,@";
            this.f344g = 0;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while");
            g(1, "abstract,alignof,as,async,await,assert,box,const,crate,copy,dyn,drop,enum,extern,fn,final,fail,impl,in,loop,let,macro,match,mod,move,mut,offsetof,override,priv,proc,pub,pure,ref,self,sizeof,static,struct,super,trait,type,typeof,union,unsafe,unsized,use,virtual,where,yield,isize,usize,str,char,bool");
            g(6, "true,false,Some,None,Ok,Err");
        } else if (i2 == 4) {
            this.f340c = 0;
            this.f341d = 2;
            this.f342e = 1;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 0;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while,auto,case,const,default,enum,extern,goto,inline,register,signed,sizeof,static,struct,switch,typedef,union,unsigned,void,volatile,char,double,short,int,long,float,uint,ulong,catch,class,delete,import,new,operator,private,protected,public,this,throw,try,typeof");
            g(1, "abstract,assert,boolean,byte,extends,final,finally,implements,import,instanceof,interface,null,native,package,strictfp,super,synchronized,throws,transient,as,base,by,checked,delegate,descending,dynamic,event,fixed,foreach,from,group,implicit,in,internal,into,is,let,lock,object,out,override,orderby,params,partial,readonly,ref,sealed,stackalloc,select,unchecked,unsafe,var,virtual,where,namespace,usingAction,Boolean,Byte,Char,DateTime,DateTimeOffset,Decimal,Double,Func,Guid,Int16,Int32,Int64,Object,SByte,Single,String,Task,TimeSpan,UInt16,UInt32,UInt64,bool,decimal,object,sbyte,string,ushort");
            g(6, "true,false,null");
        } else if (i2 == 5) {
            this.f340c = 0;
            this.f341d = 3;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 0;
            this.f345h = (char) 0;
            g(1, "break,case,chan,const,continue,default,defer,else,fallthrough,for,func,go,goto,if,import,interface,map,package,range,return,select,struct,switch,type,var,bool,byte,complex64,complex128,float32,float64,int8,int16,int32,int64,string,uint8,uint16,uint32,uint64,int,uint,uintptr,error,rune,any,comparable");
            g(6, "true,false,nil,iota");
        } else if (i2 == 6) {
            this.f340c = 0;
            this.f341d = 11;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 0;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while,auto,case,const,default,enum,extern,goto,inline,register,signed,sizeof,static,struct,switch,typedef,union,unsigned,void,volatile,char,double,short,int,long,float,uint,ulong,catch,class,delete,import,new,operator,private,protected,public,this,throw,try,typeof");
            g(1, "debugger,eval,export,function,get,null,set,undefined,var,with,Infinity,NaN");
            g(6, "true,false,null,undefined,NaN,Infinity");
        } else if (i2 == 7) {
            this.f340c = 0;
            this.f341d = 3;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,@";
            this.f344g = 0;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while");
            g(1, "abstract,and,array,as,case,catch,class,clone,const,declare,default,elseif,enddeclare,endfor,endforeach,endif,endswitch,endwhile,enum,extends,final,foreach,function,global,goto,implements,interface,instanceof,namespace,new,or,private,protected,public,static,switch,throw,trait,try,use,var,xor,die,echo,empty,exit,eval,include,include_once,isset,list,require,require_once,print,unset,__halt_compiler,self,static,parent,yield,insteadof,finally,readonly,match");
            g(6, "true,false,null,TRUE,FALSE,NULL");
        } else if (i2 == 8) {
            this.f340c = 1;
            this.f341d = 3;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 1;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while");
            g(1, "and,as,assert,class,def,del,elif,except,exec,finally,from,global,import,in,is,lambda,nonlocal,not,or,pass,print,raise,try,with,yield,False,True,None");
        } else if (i2 == 9) {
            this.f340c = 1;
            this.f341d = 7;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 1;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while");
            g(1, "alias,and,begin,case,class,def,defined,elsif,end,ensure,in,module,next,nil,not,or,redo,rescue,retry,self,super,then,undef,unless,until,when,yield,BEGIN,END");
            g(6, "true,false");
        } else if (i2 == 10) {
            this.f340c = 1;
            this.f341d = 7;
            this.f342e = 0;
            this.f343f = "+-*/\\=?!{}[]():;|&^%<>.,";
            this.f344g = 1;
            this.f345h = (char) 0;
            g(1, "break,continue,do,else,for,if,return,while");
            g(1, "case,done,elif,esac,eval,fi,function,in,local,set,then,until");
            g(6, "true,false");
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // c1.b
    public final byte a(byte b2, char c2, char[] cArr, int i2) {
        char c3;
        char c4;
        byte b3 = b2;
        if (b3 == 5) {
            return (byte) 5;
        }
        if (b3 == 8) {
            return (byte) 0;
        }
        if (b3 == 7) {
            b3 = 0;
        }
        if (i2 > 0) {
            c3 = cArr[i2 - 1];
        } else {
            c3 = 0;
        }
        if ((b3 & 15) == 2) {
            if (c3 == '\\' && (i2 < 2 || cArr[i2 - 2] != '\\')) {
                return b3;
            }
            int i3 = b3 & 48;
            if (c2 == '\"') {
                if (i3 == 0) {
                    return (byte) 64;
                }
            } else if (c2 == '\'') {
                if (i3 == 16) {
                    return (byte) 64;
                }
            } else if (c2 == '`') {
                if (i3 == 32) {
                    return (byte) 64;
                }
            } else if (c2 == '/' && i3 == 48) {
                return (byte) 64;
            }
        } else if (b3 == 3) {
            if (c2 == '\'' && c3 != '\\') {
                return (byte) 64;
            }
        } else {
            if (this.f340c == 0) {
                if (c3 == '*' && c2 == '/') {
                    return (byte) 64;
                }
                if (b3 == 21) {
                    return b3;
                }
                if (c2 == this.f345h) {
                    return (byte) 8;
                }
                if (c2 == '/') {
                    int i4 = i2 + 1;
                    if (i4 < cArr.length) {
                        c4 = cArr[i4];
                    } else {
                        c4 = 0;
                    }
                    if (c4 == '*') {
                        return (byte) 21;
                    }
                    if (c4 == '/') {
                        return (byte) 5;
                    }
                }
            } else if (c2 == '#') {
                return (byte) 5;
            }
            String str = this.f343f;
            int i5 = this.f341d;
            if (c2 == '\"') {
                if ((i5 & 2) != 0) {
                    return (byte) 2;
                }
            } else if (c2 == '\'') {
                if ((i5 & 1) != 0) {
                    return (byte) 18;
                }
                if ((this.f342e & 1) != 0) {
                    return (byte) 3;
                }
            } else if (c2 == '`') {
                if ((i5 & 4) != 0) {
                    return (byte) 34;
                }
            } else if (c2 == '/' && (8 & i5) != 0) {
                int i6 = i2 - 1;
                while (true) {
                    if (i6 < 0) {
                        break;
                    }
                    char c5 = cArr[i6];
                    if (!Character.isWhitespace(c5)) {
                        if (str.indexOf(c5) != -1) {
                            return (byte) 50;
                        }
                    } else {
                        i6--;
                    }
                }
            }
            if (b3 == 0 && str.indexOf(c2) != -1) {
                return (byte) 7;
            }
        }
        return b3;
    }

    @Override // c1.b
    public final int c() {
        return this.f338a;
    }

    @Override // c1.b
    public final byte d(byte b2) {
        if (b2 == 21) {
            return b2;
        }
        if ((b2 & 15) != 2 || (this.f344g & 1) == 0) {
            return (byte) 0;
        }
        return b2;
    }

    @Override // c1.b
    public final byte e(byte b2) {
        if (b2 == 7) {
            return (byte) 0;
        }
        return b2;
    }

    @Override // c1.b
    public final byte f(char[] cArr, int i2, int i3) {
        if (Character.isDigit(cArr[i2])) {
            return (byte) 4;
        }
        int i4 = 0;
        for (int i5 = i2; i5 < i3; i5++) {
            i4 = (i4 * 31) + cArr[i5];
        }
        int i6 = this.f339b.get(i4);
        if (i6 != 0) {
            return (byte) i6;
        }
        int i7 = this.f338a;
        if (i7 == 1 && i3 - i2 > 5 && cArr[i3 - 2] == '_' && cArr[i3 - 1] == 't') {
            return (byte) 1;
        }
        if (i7 == 9 && i3 - i2 < 6) {
            char c2 = cArr[i2];
            if (c2 == 'i' || c2 == 'u' || c2 == 'f') {
                char c3 = cArr[i2 + 1];
                if (c3 == 's' || (c3 >= '0' && c3 <= '9')) {
                    char c4 = cArr[i3 - 1];
                    if (c4 == 'e' || (c4 >= '0' && c4 <= '9')) {
                        return (byte) 1;
                    }
                    return (byte) 12;
                }
                return (byte) 12;
            }
            return (byte) 12;
        }
        return (byte) 12;
    }

    public final void g(int i2, String str) {
        SparseIntArray sparseIntArray;
        int i3 = 0;
        while (true) {
            int indexOf = str.indexOf(44, i3);
            sparseIntArray = this.f339b;
            if (indexOf <= -1) {
                break;
            }
            if (i3 != indexOf) {
                String substring = str.substring(i3, indexOf);
                int length = substring.length();
                int i4 = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    i4 = (i4 * 31) + substring.charAt(i5);
                }
                sparseIntArray.put(i4, i2);
            }
            i3 = indexOf + 1;
        }
        if (i3 < str.length()) {
            String substring2 = str.substring(i3);
            int length2 = substring2.length();
            int i6 = 0;
            for (int i7 = 0; i7 < length2; i7++) {
                i6 = (i6 * 31) + substring2.charAt(i7);
            }
            sparseIntArray.put(i6, i2);
        }
    }
}
