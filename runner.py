import contextlib
import io
import sys
import traceback

def run_code(source, input_text=""):
    output = io.StringIO()
    error_output = io.StringIO()
    input_stream = io.StringIO(input_text)
    old_stdin = sys.stdin
    scope = {"__name__": "__main__"}
    try:
        sys.stdin = input_stream
        with contextlib.redirect_stdout(output), contextlib.redirect_stderr(error_output):
            exec(compile(source, "आपका_प्रोग्राम.py", "exec"), scope, scope)
        result = output.getvalue()
        if error_output.getvalue():
            result += "\n" + error_output.getvalue()
        return result if result else "प्रोग्राम सफलतापूर्वक चला। (कोई आउटपुट नहीं)"
    except Exception as exc:
        result = output.getvalue()
        tb = traceback.TracebackException.from_exception(exc)
        frames = list(tb.stack)
        user_frames = [frame for frame in frames if frame.filename == "आपका_प्रोग्राम.py"]
        if user_frames:
            frame = user_frames[-1]
            result += "❌ ERROR DETAILS\n"
            result += "फाइल: आपका प्रोग्राम\n"
            result += "लाइन नंबर: " + str(frame.lineno) + "\n"
            result += "गलत लाइन: " + (frame.line or "(लाइन पढ़ी नहीं जा सकी)") + "\n"
            result += "एरर का प्रकार: " + type(exc).__name__ + "\n"
            result += "कारण: " + str(exc) + "\n\n"
            result += "पूरा Traceback:\n"
        else:
            result += "❌ ERROR DETAILS\n"
            result += "एरर का प्रकार: " + type(exc).__name__ + "\n"
            result += "कारण: " + str(exc) + "\n\nपूरा Traceback:\n"
        result += "".join(tb.format())
        tips = {
            "NameError": "सुझाव: Variable या function का नाम जाँचें।",
            "SyntaxError": "सुझाव: Colon (:), brackets, quotes और indentation जाँचें।",
            "IndentationError": "सुझाव: लाइन के आगे spaces और indentation ठीक करें।",
            "TypeError": "सुझाव: जिन values पर operation कर रहे हैं, उनके data types जाँचें।",
            "ValueError": "सुझाव: Input का format और value जाँचें।",
            "ZeroDivisionError": "सुझाव: किसी संख्या को शून्य से divide न करें।",
            "IndexError": "सुझाव: List/String की सीमा से बाहर index इस्तेमाल न करें।",
            "KeyError": "सुझाव: Dictionary में मौजूद key का नाम जाँचें।"
        }
        if type(exc).__name__ in tips:
            result += "\n" + tips[type(exc).__name__]
        return result
    finally:
        sys.stdin = old_stdin
