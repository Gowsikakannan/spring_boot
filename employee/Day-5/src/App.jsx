import { useEffect, useMemo, useState } from 'react'
import { Check, Circle, ClipboardList, Plus, Trash2, ListTodo, CheckCircle2, Clock3 } from 'lucide-react'

const starterTasks = [
  { id: 1, title: 'Learn React components', completed: true },
  { id: 2, title: 'Practice useState hook', completed: false },
  { id: 3, title: 'Build a task tracker', completed: false },
]

export default function App() {
  const [tasks, setTasks] = useState(() => {
    try {
      const saved = localStorage.getItem('taskflow-tasks')
      return saved ? JSON.parse(saved) : starterTasks
    } catch { return starterTasks }
  })
  const [newTask, setNewTask] = useState('')
  const [filter, setFilter] = useState('all')

  useEffect(() => { localStorage.setItem('taskflow-tasks', JSON.stringify(tasks)) }, [tasks])

  const completedCount = tasks.filter(task => task.completed).length
  const pendingCount = tasks.length - completedCount
  const completionRate = tasks.length ? Math.round(completedCount / tasks.length * 100) : 0
  const visibleTasks = useMemo(() => {
    if (filter === 'completed') return tasks.filter(task => task.completed)
    if (filter === 'pending') return tasks.filter(task => !task.completed)
    return tasks
  }, [tasks, filter])

  function addTask(event) {
    event.preventDefault()
    const title = newTask.trim()
    if (!title) return
    setTasks(current => [...current, { id: Date.now(), title, completed: false }])
    setNewTask('')
  }
  function toggleTask(id) {
    setTasks(current => current.map(task => task.id === id ? { ...task, completed: !task.completed } : task))
  }
  function deleteTask(id) {
    setTasks(current => current.filter(task => task.id !== id))
  }

  return <main className="page-shell">
    <header className="topbar">
      <a className="brand" href="#"><span className="brand-icon"><ClipboardList size={22} /></span>TaskFlow</a>
      <span className="topbar-label">DAILY PRODUCTIVITY</span>
    </header>
    <section className="welcome">
      <div><p className="eyebrow">YOUR PERSONAL WORKSPACE</p><h1>Stay on top of your <span>day.</span></h1><p className="subtitle">Add tasks, track your progress, and celebrate every little win.</p></div>
      <div className="date-pill"><span className="live-dot" /> Your task dashboard</div>
    </section>
    <section className="stats-grid" aria-label="Task statistics">
      <StatCard icon={<ListTodo size={20} />} label="Total tasks" value={tasks.length} tone="blue" />
      <StatCard icon={<CheckCircle2 size={20} />} label="Completed" value={completedCount} tone="green" />
      <StatCard icon={<Clock3 size={20} />} label="Pending" value={pendingCount} tone="orange" />
    </section>
    <section className="progress-card">
      <div className="progress-heading"><div><p className="eyebrow">YOUR PROGRESS</p><h2>Completion overview</h2></div><strong className="progress-number">{completionRate}%</strong></div>
      <div className="progress-track"><div className="progress-fill" style={{ width: `${completionRate}%` }} /></div>
      <p className="progress-caption">{completedCount} of {tasks.length} tasks completed</p>
    </section>
    <section className="task-card">
      <div className="task-card-heading"><div><p className="eyebrow">MAKE IT HAPPEN</p><h2>My tasks <span className="count-bubble">{tasks.length}</span></h2></div></div>
      <form className="add-form" onSubmit={addTask}>
        <input value={newTask} onChange={event => setNewTask(event.target.value)} placeholder="What do you need to get done?" aria-label="New task" maxLength={100} />
        <button className="add-button" type="submit" disabled={!newTask.trim()}><Plus size={18} /> Add task</button>
      </form>
      <div className="filter-row" role="tablist" aria-label="Filter tasks">
        {['all', 'pending', 'completed'].map(option => <button key={option} className={`filter-button ${filter === option ? 'active' : ''}`} onClick={() => setFilter(option)} type="button" role="tab" aria-selected={filter === option}>{option[0].toUpperCase() + option.slice(1)} ({option === 'all' ? tasks.length : option === 'pending' ? pendingCount : completedCount})</button>)}
      </div>
      <div className="task-list">
        {visibleTasks.length === 0 ? <div className="empty-state"><span className="empty-icon"><ClipboardList size={25} /></span><h3>{tasks.length === 0 ? 'Your task list is empty' : `No ${filter} tasks`}</h3><p>{tasks.length === 0 ? 'Add your first task above and get started.' : 'Try another filter or add a new task.'}</p></div> :
          visibleTasks.map(task => <article className={`task-row ${task.completed ? 'is-completed' : ''}`} key={task.id}>
            <button className="check-button" onClick={() => toggleTask(task.id)} type="button" aria-label={task.completed ? `Mark ${task.title} as pending` : `Mark ${task.title} as completed`} title={task.completed ? 'Mark as pending' : 'Mark as completed'}>
              {task.completed ? <span className="checked-icon"><Check size={15} /></span> : <Circle size={21} />}
            </button>
            <span className="task-title">{task.title}</span>
            <span className={`status-tag ${task.completed ? 'done' : 'pending'}`}>{task.completed ? 'Completed' : 'Pending'}</span>
            <button className="delete-button" onClick={() => deleteTask(task.id)} type="button" aria-label={`Delete ${task.title}`} title="Delete task"><Trash2 size={17} /></button>
          </article>)}
      </div>
      <footer className="task-footer"><span>{pendingCount} task{pendingCount === 1 ? '' : 's'} left to complete</span>{completedCount > 0 && <button className="clear-button" onClick={() => setTasks(current => current.filter(task => !task.completed))} type="button">Clear completed</button>}</footer>
    </section>
    <footer className="page-footer">A little progress each day adds up. ✨</footer>
  </main>
}

function StatCard({ icon, label, value, tone }) {
  return <article className="stat-card"><span className={`stat-icon ${tone}`}>{icon}</span><div><p>{label}</p><strong>{value}</strong></div></article>
}