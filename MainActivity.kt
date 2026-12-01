package in.rbse.pythonrunner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import org.json.JSONArray
import org.json.JSONObject

data class Program(val title: String, val category: String, val code: String)

private val starterPrograms = listOf(
    Program("दो संख्याओं का योग", "मूल Python", """a = int(input("पहली संख्या: "))
b = int(input("दूसरी संख्या: "))
print("योग =", a + b)"""),
    Program("सबसे बड़ी संख्या", "मूल Python", """a = int(input("पहली संख्या: "))
b = int(input("दूसरी संख्या: "))
c = int(input("तीसरी संख्या: "))
print("सबसे बड़ी संख्या =", max(a, b, c))"""),
    Program("गुणन तालिका", "मूल Python", """n = int(input("संख्या दर्ज करें: "))
for i in range(1, 11):
    print(n, "x", i, "=", n * i)"""),
    Program("Factorial (Recursion)", "Recursion", """def factorial(n):
    if n <= 1:
        return 1
    return n * factorial(n - 1)

n = int(input("संख्या दर्ज करें: "))
print("Factorial =", factorial(n))"""),
    Program("Fibonacci (Recursion)", "Recursion", """def fibonacci(n):
    if n <= 1:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)

terms = int(input("कितने पद: "))
for i in range(terms):
    print(fibonacci(i), end=" ")"""),
    Program("Palindrome (Recursion)", "Recursion", """def is_palindrome(text):
    if len(text) <= 1:
        return True
    if text[0] != text[-1]:
        return False
    return is_palindrome(text[1:-1])

word = input("शब्द दर्ज करें: ")
print("Palindrome" if is_palindrome(word) else "Palindrome नहीं है")"""),
    Program("Text File में लिखना", "File Handling", """with open("sample.txt", "w") as f:
    f.write("यह Python File Handling का उदाहरण है।\\n")
print("फाइल में डेटा लिख दिया गया।")"""),
    Program("Text File पढ़ना", "File Handling", """with open("sample.txt", "r") as f:
    print(f.read())"""),
    Program("फाइल की लाइनें पढ़ना", "File Handling", """with open("sample.txt", "r") as f:
    for line in f:
        print(line, end="")"""),
    Program("फाइल में अक्षर गिनना", "File Handling", """text = input("टेक्स्ट दर्ज करें: ")
print("कुल अक्षर:", len(text))
print("अक्षर:", sum(ch.isalpha() for ch in text))
print("अंक:", sum(ch.isdigit() for ch in text))
print("रिक्त स्थान:", sum(ch.isspace() for ch in text))"""),
    Program("Binary File – Pickle", "File Handling", """import pickle

student = {"name": "Amit", "marks": 85}
with open("student.dat", "wb") as f:
    pickle.dump(student, f)

with open("student.dat", "rb") as f:
    print(pickle.load(f))"""),
    Program("Stack – PUSH और POP", "Stack", """stack = []
stack.append(10)
stack.append(20)
stack.append(30)
print("Stack:", stack)
if stack:
    print("POP:", stack.pop())
print("अब Stack:", stack)"""),
    Program("Queue – Insert और Delete", "Queue", """queue = []
queue.append(10)
queue.append(20)
queue.append(30)
print("Queue:", queue)
if queue:
    print("Delete:", queue.pop(0))
print("अब Queue:", queue)"""),
    Program("Linear Search", "Searching", """numbers = [12, 25, 8, 40, 17]
key = int(input("खोजने के लिए संख्या: "))
for i in range(len(numbers)):
    if numbers[i] == key:
        print("संख्या index", i, "पर मिली")
        break
else:
    print("संख्या नहीं मिली")"""),
    Program("Binary Search", "Searching", """def binary_search(a, low, high, key):
    if low > high:
        return -1
    mid = (low + high) // 2
    if a[mid] == key:
        return mid
    if key < a[mid]:
        return binary_search(a, low, mid - 1, key)
    return binary_search(a, mid + 1, high, key)

a = [5, 10, 15, 20, 25, 30]
key = int(input("खोजने के लिए संख्या: "))
pos = binary_search(a, 0, len(a) - 1, key)
print("Index:", pos if pos != -1 else "नहीं मिला")"""),
    Program("Bubble Sort", "Sorting", """a = [64, 34, 25, 12, 22, 11, 90]
for i in range(len(a)):
    for j in range(0, len(a) - i - 1):
        if a[j] > a[j + 1]:
            a[j], a[j + 1] = a[j + 1], a[j]
print("क्रमबद्ध सूची:", a)"""),
    Program("Selection Sort", "Sorting", """a = [64, 25, 12, 22, 11]
for i in range(len(a)):
    smallest = i
    for j in range(i + 1, len(a)):
        if a[j] < a[smallest]:
            smallest = j
    a[i], a[smallest] = a[smallest], a[i]
print("क्रमबद्ध सूची:", a)"""),
    Program("Insertion Sort", "Sorting", """a = [12, 11, 13, 5, 6]
for i in range(1, len(a)):
    key = a[i]
    j = i - 1
    while j >= 0 and a[j] > key:
        a[j + 1] = a[j]
        j -= 1
    a[j + 1] = key
print("क्रमबद्ध सूची:", a)"""),
    Program("Exception Handling", "Exception", """try:
    a = int(input("पहली संख्या: "))
    b = int(input("दूसरी संख्या: "))
    print("भागफल =", a / b)
except ZeroDivisionError:
    print("शून्य से भाग नहीं दे सकते")
except ValueError:
    print("कृपया सही संख्या दर्ज करें")
finally:
    print("प्रोग्राम समाप्त")"""),
    Program("CSV File लिखना और पढ़ना", "File Handling", """import csv

rows = [["नाम", "अंक"], ["राम", 85], ["सीता", 92]]
with open("marks.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerows(rows)

with open("marks.csv", "r") as f:
    for row in csv.reader(f):
        print(row)""")
)

private val bg = Color(0xFF10151D)
private val panel = Color(0xFF19232F)
private val panel2 = Color(0xFF222F3E)
private val mint = Color(0xFF45D6A0)
private val muted = Color(0xFF9BAABA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!Python.isStarted()) Python.start(AndroidPlatform(this))
        setContent { RunnerApp(getSharedPreferences("runner", MODE_PRIVATE)) }
    }
}

@Composable
private fun RunnerApp(prefs: android.content.SharedPreferences) {
    var code by remember { mutableStateOf(starterPrograms.first().code) }
    var title by remember { mutableStateOf(starterPrograms.first().title) }
    var folder by remember { mutableStateOf(starterPrograms.first().category) }
    var output by remember { mutableStateOf("आपका आउटपुट यहाँ दिखाई देगा।") }
    var outputVisible by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf("") }
    var running by remember { mutableStateOf(false) }
    var saveDialog by remember { mutableStateOf(false) }
    var saveName by remember { mutableStateOf("") }
    var selectedFolder by remember { mutableStateOf("सभी प्रोग्राम") }
    var showFiles by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(loadSaved(prefs)) }

    val folders = listOf("सभी प्रोग्राम", "मूल Python", "Recursion", "File Handling", "Stack", "Queue", "Searching", "Sorting", "Exception", "मेरे प्रोग्राम")
    val allPrograms = remember(saved) { starterPrograms + saved }
    val visiblePrograms = allPrograms.filter { selectedFolder == "सभी प्रोग्राम" || it.category == selectedFolder }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = mint, background = bg, surface = panel,
        onBackground = Color.White, onSurface = Color.White
    )) {
        BoxWithConstraints(Modifier.fillMaxSize().background(bg).statusBarsPadding().navigationBarsPadding()) {
            val wide = maxWidth > maxHeight
            if (wide) {
                Row(Modifier.fillMaxSize().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Sidebar(
                        modifier = Modifier.width(220.dp).fillMaxHeight(),
                        folders = folders, selected = selectedFolder,
                        onFolder = { selectedFolder = it; showFiles = true },
                        onNew = { title = "नया प्रोग्राम"; folder = "मेरे प्रोग्राम"; code = ""; output = "नया प्रोग्राम तैयार है।"; outputVisible = false; showFiles = false },
                        onSaved = { saved = loadSaved(prefs); selectedFolder = "मेरे प्रोग्राम"; showFiles = true }
                    )
                    if (showFiles) {
                        ProgramList(visiblePrograms, Modifier.width(250.dp).fillMaxHeight(), onSelect = {
                            title = it.title; folder = it.category; code = it.code; output = "प्रोग्राम खुल गया। चलाने के लिए Run दबाएँ।"; outputVisible = false; showFiles = false
                        })
                    }
                    EditorPane(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        title = title, code = code, onCode = { code = it },
                        inputText = inputText, onInput = { inputText = it },
                        output = output, outputVisible = outputVisible, onHideOutput = { outputVisible = false },
                        onRun = { output = runPython(code, inputText); outputVisible = true },
                        onSave = { saveName = title; saveDialog = true },
                        onClear = { code = ""; output = "एडिटर साफ़ कर दिया गया।" },
                        wide = true
                    )
                }
            } else {
                Column(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Header(onNew = { title = "नया प्रोग्राम"; folder = "मेरे प्रोग्राम"; code = ""; output = "नया प्रोग्राम तैयार है।"; outputVisible = false },
                        onFiles = { showFiles = !showFiles })
                    if (showFiles) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            ScrollableTabRow(selectedTabIndex = folders.indexOf(selectedFolder).coerceAtLeast(0), edgePadding = 0.dp) {
                                folders.forEachIndexed { index, f ->
                                    Tab(selected = selectedFolder == f, onClick = { selectedFolder = f }, text = { Text(f, fontSize = 11.sp) })
                                }
                            }
                        }
                        ProgramList(visiblePrograms, Modifier.weight(1f).fillMaxWidth(), onSelect = {
                            title = it.title; folder = it.category; code = it.code; output = "प्रोग्राम खुल गया।"; outputVisible = false; showFiles = false
                        })
                    } else {
                        EditorPane(
                            modifier = Modifier.weight(1f).fillMaxWidth(),
                            title = title, code = code, onCode = { code = it },
                            inputText = inputText, onInput = { inputText = it },
                            output = output, outputVisible = outputVisible, onHideOutput = { outputVisible = false },
                            onRun = { output = runPython(code, inputText); outputVisible = true },
                            onSave = { saveName = title; saveDialog = true },
                            onClear = { code = ""; output = "एडिटर साफ़ कर दिया गया।" },
                            wide = false
                        )
                    }
                }
            }
        }

        if (saveDialog) {
            AlertDialog(
                onDismissRequest = { saveDialog = false },
                title = { Text("प्रोग्राम सेव करें") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = saveName, onValueChange = { saveName = it }, label = { Text("प्रोग्राम का नाम") })
                        Text("फोल्डर: मेरे प्रोग्राम", color = muted, fontSize = 12.sp)
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        val name = saveName.trim().ifBlank { "मेरा प्रोग्राम" }
                        val newItem = Program(name, "मेरे प्रोग्राम", code)
                        saved = (saved.filterNot { it.title == name } + newItem)
                        savePrograms(prefs, saved)
                        title = name; folder = "मेरे प्रोग्राम"; saveDialog = false
                    }) { Text("सेव करें") }
                },
                dismissButton = { TextButton(onClick = { saveDialog = false }) { Text("रद्द करें") } }
            )
        }
    }
}

@Composable
private fun Header(onNew: () -> Unit, onFiles: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("PYTHON RUNNER", color = mint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Class 12 • RBSE", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            IconButton(onClick = onFiles) { Icon(Icons.Default.FolderOpen, "Files", tint = mint) }
            IconButton(onClick = onNew) { Icon(Icons.Default.Add, "New", tint = mint) }
        }
    }
}

@Composable
private fun Sidebar(
    modifier: Modifier, folders: List<String>, selected: String,
    onFolder: (String) -> Unit, onNew: () -> Unit, onSaved: () -> Unit
) {
    Column(modifier.background(panel, RoundedCornerShape(16.dp)).padding(12.dp)) {
        Text("PYTHON LAB", color = mint, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        Text("RBSE • कक्षा 12", color = muted, fontSize = 11.sp)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNew, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = mint, contentColor = bg)) {
            Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("नया प्रोग्राम")
        }
        Spacer(Modifier.height(14.dp))
        Text("FOLDERS", color = muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        folders.forEach { f ->
            Row(
                Modifier.fillMaxWidth().padding(vertical = 2.dp)
                    .background(if (selected == f) panel2 else Color.Transparent, RoundedCornerShape(8.dp))
                    .clickable { onFolder(f) }.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(if (f == "सभी प्रोग्राम") Icons.Default.Code else Icons.Default.Folder, null, tint = if (selected == f) mint else muted, modifier = Modifier.size(17.dp))
                Spacer(Modifier.width(8.dp))
                Text(f, color = Color.White, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.weight(1f))
        Text("आपके सेव किए प्रोग्राम", color = muted, fontSize = 10.sp)
        TextButton(onClick = onSaved) { Text("मेरे प्रोग्राम खोलें", color = mint) }
    }
}

@Composable
private fun ProgramList(programs: List<Program>, modifier: Modifier, onSelect: (Program) -> Unit) {
    Column(modifier.background(panel, RoundedCornerShape(14.dp)).padding(10.dp)) {
        Text("PROGRAMS", color = mint, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Spacer(Modifier.height(8.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(programs) { p ->
                Column(Modifier.fillMaxWidth().background(panel2, RoundedCornerShape(9.dp))
                    .clickable { onSelect(p) }.padding(10.dp)) {
                    Text(p.title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Text(p.category, color = muted, fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
private fun EditorPane(
    modifier: Modifier, title: String, code: String, onCode: (String) -> Unit,
    inputText: String, onInput: (String) -> Unit, output: String, outputVisible: Boolean,
    onHideOutput: () -> Unit, onRun: () -> Unit, onSave: () -> Unit, onClear: () -> Unit, wide: Boolean
) {
    Column(modifier.background(bg), verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text("Python 3 • $title.py", color = muted, fontSize = 10.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(
                    onClick = onSave,
                    modifier = Modifier.height(if (wide) 52.dp else 46.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(Icons.Default.Save, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(5.dp)); Text("Save")
                }
                Button(
                    onClick = onRun,
                    modifier = Modifier.height(if (wide) 62.dp else 54.dp).width(if (wide) 164.dp else 126.dp),
                    shape = RoundedCornerShape(13.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = mint, contentColor = bg)
                ) {
                    Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(if (wide) 30.dp else 26.dp))
                    Spacer(Modifier.width(5.dp))
                    Text("RUN", fontSize = if (wide) 20.sp else 18.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onClear, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)) {
                Icon(Icons.Default.Delete, null, tint = muted, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(4.dp)); Text("कोड साफ़ करें", color = muted, fontSize = 11.sp)
            }
        }

        Text("CODE EDITOR", color = muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Surface(
            Modifier.weight(if (outputVisible) 0.72f else 1f).fillMaxWidth(),
            color = panel, shape = RoundedCornerShape(12.dp)
        ) {
            BasicTextField(
                value = code, onValueChange = onCode,
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                textStyle = TextStyle(color = Color(0xFFE8EDF4), fontFamily = FontFamily.Monospace, fontSize = 14.sp, lineHeight = 21.sp),
                cursorBrush = androidx.compose.ui.graphics.SolidColor(mint),
                decorationBox = { inner ->
                    Box {
                        if (code.isEmpty()) Text("# यहाँ अपना Python प्रोग्राम लिखें...", color = muted, fontFamily = FontFamily.Monospace)
                        inner()
                    }
                }
            )
        }

        Text("INPUT  •  input() के जवाब हर नई लाइन में", color = muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = inputText, onValueChange = onInput, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("जैसे: 10 फिर अगली लाइन में 20", fontSize = 11.sp) },
            minLines = 1, maxLines = 2,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = panel, unfocusedContainerColor = panel,
                focusedBorderColor = mint, unfocusedBorderColor = panel2
            )
        )

        if (outputVisible) {
            Surface(
                Modifier.fillMaxWidth().weight(0.48f),
                color = Color(0xFF080D13), shape = RoundedCornerShape(12.dp)
            ) {
                Column(Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 8.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("OUTPUT / ERROR", color = mint, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        TextButton(onClick = onHideOutput, contentPadding = PaddingValues(horizontal = 7.dp, vertical = 0.dp)) {
                            Icon(Icons.Default.Close, null, tint = muted, modifier = Modifier.size(15.dp))
                            Text("छिपाएँ", color = muted, fontSize = 10.sp)
                        }
                    }
                    Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                        Text(
                            output,
                            color = if (output.contains("Traceback") || output.contains("Error:") || output.contains("❌")) Color(0xFFFFA6A6) else Color(0xFF9BE7BD),
                            fontFamily = FontFamily.Monospace, fontSize = 11.sp, lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}

private fun runPython(code: String, input: String): String {
    return try {
        Python.getInstance().getModule("runner").callAttr("run_code", code, input).toString()
    } catch (e: Exception) {
        "ऐप रनटाइम त्रुटि:\n${e.message ?: e.toString()}"
    }
}

private fun loadSaved(prefs: android.content.SharedPreferences): List<Program> {
    return try {
        val arr = JSONArray(prefs.getString("saved_programs", "[]"))
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            Program(o.getString("title"), "मेरे प्रोग्राम", o.getString("code"))
        }
    } catch (_: Exception) { emptyList() }
}

private fun savePrograms(prefs: android.content.SharedPreferences, items: List<Program>) {
    val arr = JSONArray()
    items.filter { it.category == "मेरे प्रोग्राम" }.forEach {
        arr.put(JSONObject().put("title", it.title).put("code", it.code))
    }
    prefs.edit().putString("saved_programs", arr.toString()).apply()
}
