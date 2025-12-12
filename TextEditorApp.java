import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultHighlighter;
import javax.swing.text.Highlighter;
import javax.swing.text.Highlighter.HighlightPainter;
import javax.swing.undo.UndoManager;
import javax.swing.*;

public class TextEditorApp {

	private String path;
	private JTextArea area;
	private TextInfo t;
	private Color highlightColor;
	
	public TextEditorApp()
	{
		JFrame frame = new JFrame("Text Editor");
		frame.setSize(600, 600);
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		JPanel panel = new JPanel();
		
		//Creates a Menu
		JMenuBar bar = new JMenuBar();
		
		//File Menu
		JMenu fileMenu = new JMenu("File");
		JMenuItem openMI = new JMenuItem("Open");
		openMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
		JMenuItem saveMI = new JMenuItem("Save");
		saveMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
		JMenuItem saveAsMI = new JMenuItem("Save As");
		saveAsMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK + ActionEvent.SHIFT_MASK));
		
		fileMenu.add(openMI);
		fileMenu.addSeparator();
		fileMenu.add(saveMI);
		fileMenu.add(saveAsMI);
		
		//Edit Menu
		JMenu editMenu = new JMenu("Edit");
		JMenuItem undoMI = new JMenuItem("Undo");
		undoMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, ActionEvent.CTRL_MASK));
		JMenuItem redoMI = new JMenuItem("Redo");
		redoMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, ActionEvent.CTRL_MASK + ActionEvent.SHIFT_MASK));
		JMenuItem cutMI = new JMenuItem("Cut");
		cutMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
		JMenuItem copyMI = new JMenuItem("Copy");
		copyMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
		JMenuItem pasteMI = new JMenuItem("Paste");
		pasteMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, ActionEvent.CTRL_MASK));
		JMenuItem findMI = new JMenuItem("Find");
		findMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, ActionEvent.CTRL_MASK));
		JMenuItem findAndReplaceMI = new JMenuItem("Find and Replace");
		findAndReplaceMI.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, ActionEvent.CTRL_MASK + ActionEvent.SHIFT_MASK));
		
		editMenu.add(undoMI);
		editMenu.add(redoMI);
		editMenu.addSeparator();
		editMenu.add(cutMI);
		editMenu.add(copyMI);
		editMenu.add(pasteMI);
		editMenu.addSeparator();
		editMenu.add(findMI);
		editMenu.add(findAndReplaceMI);
		
		//Word info Menu
		JMenu wordInfoMenu = new JMenu("Word Info");
		JMenuItem wordCountMI = new JMenuItem("Word Count");
		JMenuItem shortestWordMI = new JMenuItem("Shorest Word");
		JMenuItem longestWordMI = new JMenuItem("Longest Word");
		JMenuItem averageWordLengthMI = new JMenuItem("Average Word Length");
		
		wordInfoMenu.add(wordCountMI);
		wordInfoMenu.addSeparator();
		wordInfoMenu.add(shortestWordMI);
		wordInfoMenu.add(longestWordMI);
		wordInfoMenu.add(averageWordLengthMI);
		
		//Format Menu
		JMenu formatInfoMenu = new JMenu("Format");
		JMenu fontMI = new JMenu("Font");
		JMenuItem fontsMI = new JMenuItem("Fonts");
		JMenuItem boldMI = new JMenuItem("Bold");
		JMenuItem italicMI = new JMenuItem("Italic");
		JMenuItem fontSizeMI = new JMenuItem("Font Size");
		JMenuItem textColorMI = new JMenuItem("Text Color");
		JMenu highlighterMenu = new JMenu("Highlighter");
		JMenuItem highlightMI = new JMenuItem("Highlight");
		JMenuItem highlightColorMI = new JMenuItem("Change Highlight Color");
		JMenuItem highlightRemoveMI = new JMenuItem("Remove All Highlights");

		formatInfoMenu.add(fontMI);
		fontMI.add(fontsMI);
		fontMI.add(boldMI);
		fontMI.add(italicMI);
		formatInfoMenu.add(fontSizeMI);
		formatInfoMenu.add(textColorMI);
		formatInfoMenu.add(highlighterMenu);
		highlighterMenu.add(highlightMI);
		highlighterMenu.add(highlightColorMI);
		highlighterMenu.add(highlightRemoveMI);
		
		bar.add(fileMenu);
		bar.add(editMenu);
		bar.add(wordInfoMenu);
		bar.add(formatInfoMenu);
		
		//Creates a Text Area
		area = new JTextArea(35, 45);
		
		//Attaches UndoManager to document
		UndoManager manager = new UndoManager();
		area.getDocument().addUndoableEditListener(manager);
		
		//ADD COMENTS TO PANEL
		panel.add(area);
		
		//Close Button
		WindowListener close = new WindowListener() {
			@Override
			public void windowClosing(WindowEvent e) {
				
				int option = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit the appilcation? Make sure to save your work!");
				if(option == 0)
				{
					System.exit(0);
				}
			}

			@Override
			public void windowOpened(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void windowClosed(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void windowIconified(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void windowDeiconified(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void windowActivated(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void windowDeactivated(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
		};
		frame.addWindowListener(close);
		
		//!!File Action Listeners!!
		
		//Open Button
		ActionListener openListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser chooser = new JFileChooser();
				chooser.showOpenDialog(null);
				String openPath = chooser.getSelectedFile().getAbsolutePath();
				File file = new File(openPath);
				try {
					Scanner scanner = new Scanner(file);
					String text = "";
					while(scanner.hasNextLine())
					{
						text += scanner.nextLine();
					}
					area.setText(text);
					
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					System.out.println("Error");
				}
				
			}
		};
		openMI.addActionListener(openListener);
		
		//Save As Button
		ActionListener saveAsListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				saveAs();
			}
		};
		saveAsMI.addActionListener(saveAsListener);
		
		//Save Button
		ActionListener saveListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(path == null)
				{
					saveAs();
				}
				else {
				File file = new File(path);
				try 
				{
					file.createNewFile();
					FileWriter writer = new FileWriter(file);
					writer.write(area.getText());
					writer.close();
				} 
				catch (IOException e1) 
				{
					// TODO Auto-generated catch block
					System.out.println("Error");
				}
				}
			}
		};
		saveMI.addActionListener(saveListener);
		
		//!!Edit Action Listeners!!
		
		//Undo Button
		ActionListener undoListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				manager.undo();
			}
		};
		undoMI.addActionListener(undoListener);
		
		//Redo Button
		ActionListener redoListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				manager.redo();
				
			}
		};
		redoMI.addActionListener(redoListener);
		
		//Cut Button
		ActionListener cutListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				area.cut();	
			}
		};
		cutMI.addActionListener(cutListener);
		
		//Copy Button
		ActionListener copyListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				area.copy();	
			}
		};
		copyMI.addActionListener(copyListener);
		
		//Paste Button
		ActionListener pasteListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				area.paste();
			}
		};
		pasteMI.addActionListener(pasteListener);
		
		//Find Button
		ActionListener findListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				String word = JOptionPane.showInputDialog("Find: ");
				Boolean find = t.find(word);
				if(find)
				{
					String words = area.getText();
					words.indexOf(word);
					area.select(words.indexOf(word), (words.indexOf(word) + word.length()));
				}
				
			}
		};
		findMI.addActionListener(findListener);
		
		//Find and Replace Button
		ActionListener findAndReplaceListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				String word = JOptionPane.showInputDialog("Find: ");
				String newWord = JOptionPane.showInputDialog("Replace With: ");
				Boolean find = t.find(word);
				if(find)
				{
					String words = area.getText();
					words.indexOf(word);
					area.replaceRange(newWord, words.indexOf(word), (words.indexOf(word) + word.length()));
				}
			}
		};
		findAndReplaceMI.addActionListener(findAndReplaceListener);
		
		//!!WordInfo Action Listeners!!
		
		//Word Count Button
		ActionListener wordCountListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				int numWords = t.numWords();
				JOptionPane.showMessageDialog(null, "Number of Words: " + numWords);
			}
		};
		wordCountMI.addActionListener(wordCountListener);
		
		//Shortest Word 
		ActionListener shortestWordListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				String shortestWord = t.shortestWord();
				JOptionPane.showMessageDialog(null, "Shortest Word: " + shortestWord);
				
			}
		};
		shortestWordMI.addActionListener(shortestWordListener);
		
		//Longest Word
		ActionListener longestWordListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				String longestWord = t.longestWord();
				JOptionPane.showMessageDialog(null, "Longest Word: " + longestWord);
				
			}
		};
		longestWordMI.addActionListener(longestWordListener);
		
		//Average word length
		ActionListener averageWordLengthListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				t = new TextInfo(area.getText());
				int avgWordLength = t.averageWordLength();
				JOptionPane.showMessageDialog(null, "Average Word Length: " + avgWordLength);
				
			}
		};
		averageWordLengthMI.addActionListener(averageWordLengthListener);
		
		//!!Format Action Listeners!!
		
		//Font Button
		ActionListener fontListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String[] select = {"Arial", "Times New Roman", "Gill Sans", "Impact", "Comic Sans MS"};
				String f = (String) JOptionPane.showInputDialog(null, "Select", "Font Style", JOptionPane.PLAIN_MESSAGE, null, select, select[0]);
				Font font = new Font(f, area.getFont().getStyle(), area.getFont().getSize());
				area.setFont(font);
				
			}
		};
		fontsMI.addActionListener(fontListener);
		
		//Bold button
		ActionListener boldListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Font bold = new Font(area.getFont().getFontName(), Font.BOLD, area.getFont().getSize());
				area.setFont(bold);
			}
		};
		boldMI.addActionListener(boldListener);
		
		//Italic Button
		ActionListener italicListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Font italic = new Font(area.getFont().getFontName(), Font.ITALIC, area.getFont().getSize());
				area.setFont(italic);
			}
		};
		italicMI.addActionListener(italicListener);
		
		//Text Color Button
		ActionListener textColorListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Color newColor = JColorChooser.showDialog(null, "Choose a Color", Color.BLACK);
				area.setForeground(newColor);
				
			}
		};
		textColorMI.addActionListener(textColorListener);
		
		//Highlight Text Button
		ActionListener highlightListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Highlighter h = area.getHighlighter();
					HighlightPainter p = new DefaultHighlighter.DefaultHighlightPainter(highlightColor);
					String word = area.getSelectedText();
					int start = area.getSelectionEnd()-word.length();
					int end = area.getSelectionEnd();
					h.addHighlight(start, end, p);

				} catch (BadLocationException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		};
		highlightMI.addActionListener(highlightListener);
		
		//Change Highlight Color button
		ActionListener highlightColorListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				highlightColor = JColorChooser.showDialog(null, "Choose a Colr", Color.BLACK);
				
			}
		};
		highlightColorMI.addActionListener(highlightColorListener);
		
		//Remove Highlight button
		ActionListener highlightRemoveListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
					Highlighter h = area.getHighlighter();
					h.removeAllHighlights();
			}
		};
		highlightRemoveMI.addActionListener(highlightRemoveListener);
		
		//Font Size Button
		ActionListener fontSizeListener = new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int s = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Font Size; "));
				Font size = new Font(area.getFont().getFontName(), area.getFont().getStyle(), s);
				area.setFont(size);
			}
		};
		fontSizeMI.addActionListener(fontSizeListener);
		
		frame.setJMenuBar(bar);
		frame.add(panel);
		frame.setVisible(true);
	}
	
	public void saveAs()
	{
		JFileChooser saveChooser = new JFileChooser();
		saveChooser.showSaveDialog(null);
		path = saveChooser.getSelectedFile().getAbsolutePath();
		File file = new File(path);
		try 
		{
			file.createNewFile();
			FileWriter writer = new FileWriter(file);
			writer.write(area.getText());
			writer.close();
		} 
		catch (IOException e1) 
		{
			// TODO Auto-generated catch block
			System.out.println("Error");
		}
	}
	
	public static void main(String[] args) {
		
		System.setProperty("apple.laf.useScreenMenuBar", "true");
		System.setProperty("apple.awt.application.name", "Text Editor");
		
		new TextEditorApp();

	}
}