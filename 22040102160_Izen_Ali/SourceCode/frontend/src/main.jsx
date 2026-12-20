import React from 'react';
import {createRoot} from 'react-dom/client';
import {createTheme,ThemeProvider,CssBaseline} from '@mui/material';
import App from './App.jsx';
import './style.css';
const theme=createTheme({palette:{mode:'light',primary:{main:'#26394f'},secondary:{main:'#a7713e'},background:{default:'#f8f5ee',paper:'#fff'},text:{primary:'#222936',secondary:'#666a70'}},typography:{fontFamily:'Inter, system-ui, Arial, sans-serif',button:{textTransform:'none',fontWeight:650},h1:{fontWeight:750},h2:{fontWeight:730,fontFamily:"Georgia, serif"},h4:{fontWeight:720},h6:{fontWeight:680}},shape:{borderRadius:12},components:{MuiButton:{defaultProps:{disableElevation:true}},MuiCard:{defaultProps:{variant:'outlined'}}}});
createRoot(document.getElementById('root')).render(<ThemeProvider theme={theme}><CssBaseline/><App/></ThemeProvider>);
