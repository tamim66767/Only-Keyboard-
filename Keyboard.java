package com.gulshankeys;
import android.inputmethodservice.InputMethodService;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import java.util.*;
public class Keyboard extends InputMethodService {
 LinearLayout root; boolean shift=false,symbols=false,auto=true,privateField=false; String mode="Gulshan";
 static final String[] MODES={"Gulshan","English","Casual","Flirty","Pro"};
 static final Map<String,String> WORDS=new HashMap<>();
 static {String[][] p={{"tmi","tumi"},{"tmr","tomar"},{"tmk","tomake"},{"amr","amar"},{"onk","onek"},{"naah","na"},{"nay","nai"},{"valo","bhalo"},{"kno","keno"},{"jst","just"},{"teh","the"},{"recieve","receive"},{"dont","don't"},{"cant","can't"},{"pls","please"},{"thnks","thanks"},{"u","you"},{"ur","your"},{"ami","ami"}};for(String[] a:p)WORDS.put(a[0],a[1]);}
 public void onStartInput(EditorInfo e,boolean restarting){super.onStartInput(e,restarting);int c=e.inputType&InputType.TYPE_MASK_CLASS,v=e.inputType&InputType.TYPE_MASK_VARIATION;privateField=(c==InputType.TYPE_CLASS_TEXT&&(v==InputType.TYPE_TEXT_VARIATION_PASSWORD||v==InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD||v==InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD||v==InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS||v==InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS))||(c==InputType.TYPE_CLASS_NUMBER&&v==InputType.TYPE_NUMBER_VARIATION_PASSWORD)||(e.imeOptions&0x1000000)!=0;shift=false;symbols=c==InputType.TYPE_CLASS_NUMBER||c==InputType.TYPE_CLASS_PHONE;if(root!=null)draw();}
 public View onCreateInputView(){root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(4),dp(5),dp(4),dp(5));root.setBackgroundColor(0xff11131d);draw();return root;}
 void draw(){if(root==null)return;root.removeAllViews();LinearLayout bar=row();key(bar,mode+" ▾",()->{String[] modes=MODES;int i=Arrays.asList(modes).indexOf(mode);mode=modes[(i+1)%modes.length];draw();},1.5f,true);key(bar,auto?"Auto ON":"Auto OFF",()->{auto=!auto;draw();},1.2f,true);key(bar,privateField?"Private":"Rewrite ✨",()->rewrite(),1.4f,true);key(bar,"◎",()->((InputMethodManager)getSystemService(INPUT_METHOD_SERVICE)).showInputMethodPicker(),.6f,true);
 String[] rows=symbols?new String[]{"1234567890","@#$%&-+()","!?.,:;\"'"}:new String[]{"qwertyuiop","asdfghjkl","zxcvbnm"};
 for(int i=0;i<rows.length;i++){LinearLayout r=row();if(i==2)key(r,"⇧",()->{shift=!shift;draw();},1.35f,true);for(char ch:rows[i].toCharArray()){String s=String.valueOf(shift?Character.toUpperCase(ch):ch);key(r,s,()->{commit(s);if(shift){shift=false;draw();}},1,false);}if(i==2)key(r,"⌫",()->{InputConnection ic=getCurrentInputConnection();if(ic!=null){CharSequence sel=ic.getSelectedText(0);if(sel!=null&&sel.length()>0)ic.commitText("",1);else ic.deleteSurroundingTextInCodePoints(1,0);}},1.35f,true);}
 LinearLayout r=row();key(r,symbols?"ABC":"?123",()->{symbols=!symbols;draw();},1.4f,true);key(r,",",()->commit(","),.7f,false);key(r,"Space",()->space(),4.3f,false);key(r,".",()->commit("."),.7f,false);key(r,"↵",()->enter(),1.2f,true);}
 LinearLayout row(){LinearLayout r=new LinearLayout(this);r.setGravity(Gravity.CENTER);root.addView(r,new LinearLayout.LayoutParams(-1,-2));return r;}
 void key(LinearLayout r,String label,Runnable action,float weight,boolean accent){Button b=new Button(this);b.setText(label);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(14);b.setPadding(0,0,0,0);b.setMinWidth(0);b.setMinimumWidth(0);b.setStateListAnimator(null);GradientDrawable bg=new GradientDrawable();bg.setColor(accent?0xff44356c:0xff303443);bg.setCornerRadius(dp(8));b.setBackground(bg);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,dp(46),weight);p.setMargins(dp(2),dp(2),dp(2),dp(2));r.addView(b,p);b.setOnClickListener(v->action.run());}
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}void commit(String s){InputConnection ic=getCurrentInputConnection();if(ic!=null)ic.commitText(s,1);}
 void enter(){InputConnection ic=getCurrentInputConnection();EditorInfo e=getCurrentInputEditorInfo();if(ic==null)return;int a=e==null?0:e.imeOptions&EditorInfo.IME_MASK_ACTION;if(a!=0&&a!=EditorInfo.IME_ACTION_NONE)ic.performEditorAction(a);else ic.commitText("\n",1);}
 void space(){InputConnection ic=getCurrentInputConnection();if(ic==null)return;if(auto&&!privateField){CharSequence cs=ic.getTextBeforeCursor(80,0);if(cs!=null){String s=cs.toString();int i=s.length();while(i>0&&Character.isLetter(s.charAt(i-1)))i--;String w=s.substring(i),f=WORDS.get(w.toLowerCase(Locale.ROOT));if(f!=null&&!f.equals(w)){if(!w.isEmpty()&&Character.isUpperCase(w.charAt(0)))f=Character.toUpperCase(f.charAt(0))+f.substring(1);ic.deleteSurroundingText(w.length(),0);ic.commitText(f,1);}}}ic.commitText(" ",1);}
 // Offline phrase rules, not a language model. Rewrite only text before cursor in current sentence.
 static String transform(String s,String mode){String out=s.trim();String low=out.toLowerCase(Locale.ROOT);String result=null;
 if(mode.equals("Gulshan")||mode.equals("Casual")||mode.equals("Flirty")){
 if(low.matches("tmi (amr|amar) (sathe|shathe) kotha bolo na(h|i|y)? (kno|keno)[?]?$"))result="Why don't you talk to me anymore?";
 else if(low.matches("tmi ajke onk pretty lag(taso|tacho|tese|taso)[.!]?$"))result="You look so pretty today!";
 else if(low.matches("ki (korcho|korteso|koro)[?]?$"))result="What are you up to?";
 else if(low.matches("kemon acho[?]?$"))result="How are you doing?";
 else if(low.matches("(tomake|tmk) (onek|onk) miss (kori|kortesi)[.!]?$"))result="I miss you so much.";
 }
 if(result==null){StringBuilder b=new StringBuilder();for(String w:out.split("\\s+")){String f=WORDS.get(w.toLowerCase(Locale.ROOT));if(f==null)f=w;if(b.length()>0)b.append(' ');b.append(f);}result=b.toString();if(!result.isEmpty()&&(mode.equals("English")||mode.equals("Pro")||mode.equals("Casual")||mode.equals("Flirty"))){result=Character.toUpperCase(result.charAt(0))+result.substring(1);if(!result.matches(".*[.!?]$"))result+=".";}}
 if(mode.equals("Flirty")&&result.equals("You look so pretty today!"))result="You look so pretty today, seriously!";return result;}
 void rewrite(){InputConnection ic=getCurrentInputConnection();if(ic==null||privateField)return;CharSequence cs=ic.getTextBeforeCursor(500,0);if(cs==null)return;String s=cs.toString();int end=s.length();while(end>0&&Character.isWhitespace(s.charAt(end-1)))end--;if(end==0)return;int start=0;for(int i=end-1;i>=0;i--){char c=s.charAt(i);if(c=='\n'||((c=='.'||c=='!'||c=='?')&&i<end-1)){start=i+1;break;}}while(start<end&&s.charAt(start)==' ')start++;String part=s.substring(start,end),tail=s.substring(end);String result=transform(part,mode);if(result.equals(part))return;ic.beginBatchEdit();ic.deleteSurroundingText(s.length()-start,0);ic.commitText(result+tail,1);ic.endBatchEdit();}
}
